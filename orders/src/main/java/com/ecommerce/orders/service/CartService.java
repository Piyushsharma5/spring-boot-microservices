package com.ecommerce.orders.service;

import com.ecommerce.orders.clients.ProductServiceClient;
import com.ecommerce.orders.clients.UserServiceClient;
import com.ecommerce.orders.dto.CartItemRequest;
import com.ecommerce.orders.dto.ProductResponse;
import com.ecommerce.orders.dto.UserResponse;
import com.ecommerce.orders.model.CartItem;
import com.ecommerce.orders.repository.CartItemRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final ProductServiceClient productServiceClient;
    private final UserServiceClient userServiceClient;
    int attempt=0;

    //@CircuitBreaker(name = "productService", fallbackMethod = "addToCartFallBack") //Name of the circuit breaker instance created in order-service.yml
    @Retry(name = "retryBreaker", fallbackMethod = "addToCartFallBack") //Using Retry method instead of  circuit breaker so that it can try for sometime before marking the request as failure.
    public boolean addToCart(String userId, CartItemRequest request) {
        System.out.println("Attempt Count"+ ++attempt);
        // Look for product
        ProductResponse productResponse = productServiceClient.getProductDetails(request.getProductId());


    if (productResponse == null || productResponse.getStockQuantity() < request.getQuantity())
            return false;

    UserResponse userResponse = null;

    try{
     userResponse = userServiceClient.getUserDetails(userId);
    } catch (RuntimeException e) {
        return false;
    }
           if(userResponse == null){
               return false;
           }


    CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId, request.getProductId());
        if (existingCartItem != null) {
            // Update the quantity
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCartItem);
        }
        else{
            CartItem cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }
            return true;
    }

    //Fallback method: It has the same parameter as the method it is protecting + an extra exception variable.
    public boolean addToCartFallBack(String userId,
                                     CartItemRequest request,
                                     Exception exception) {
        System.out.println("FallBack Called");
        return false;
    }

    public boolean deleteItemFromCart(String userId, String productId) {

//        Optional<Product> productOpt = productRepository.findById(productId);
//
//        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
//
//        if(productOpt.isPresent() && userOpt.isPresent()) {
//            cartItemRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
//            return true;
//        }
//        return false;
//    }
          CartItem cartItem =  cartItemRepository.findByUserIdAndProductId(userId,productId);
          if(cartItem != null){
          cartItemRepository.delete(cartItem);
          return true;
          }
          return false;
    }

    public List<CartItem> getCart(String userId) {
//        return userRepository.findById(Long.valueOf(userId))
//                .map(cartItemRepository::findByUser)
//                .orElseGet(List::of);

        return cartItemRepository.findByUserId(userId);

    }

    public void clearCart(String userId) {
        //userRepository.findById(Long.valueOf(userId)).ifPresent(cartItemRepository::deleteByUser);
    cartItemRepository.deleteByUserId(userId);
    }
}
