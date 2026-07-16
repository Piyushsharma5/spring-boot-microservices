package org.ecommerce.user.configtest;

import com.mongodb.ConnectionString;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.mongodb.autoconfigure.MongoProperties;
import org.springframework.boot.autoconfigure.mongo.MongoProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements CommandLineRunner {

    @Autowired

    private Environment environment;

    @Autowired

    private MongoTemplate mongoTemplate;

    @Autowired

    private ApplicationContext context;

    @Autowired

    private MongoProperties mongoProperties;

    //@Override

//    public void run(String... args) {
//
//        System.out.println("MONGO_URL = " + environment.getProperty("MONGO_URL"));
//
//        System.out.println("spring.data.mongodb.uri = "
//
//                + environment.getProperty("spring.data.mongodb.uri"));
//
//        System.out.println("spring.data.mongodb.database = "
//
//                + environment.getProperty("spring.data.mongodb.database"));
//
//        System.out.println("MongoTemplate DB = "
//
//                + mongoTemplate.getDb().getName());
//
//    }

    @Value("${spring.data.mongodb.uri}")

    private String uri;

    @Override

    public void run(String... args) {

        ConnectionString cs = new ConnectionString(uri);

        System.out.println("URI = " + uri);

        System.out.println("Database in URI = " + cs.getDatabase());

        System.out.println("MongoTemplate DB = " + mongoTemplate.getDb().getName());
        System.out.println(mongoTemplate.getMongoDatabaseFactory());
        System.out.println(mongoTemplate.getConverter());


        System.out.println("MongoDatabaseFactory = "

                + mongoTemplate.getMongoDatabaseFactory().getMongoDatabase().getName());

        System.out.println("MongoProperties = " + mongoProperties);



        System.out.println(context.getBeanNamesForType(MongoDatabaseFactory.class).length);

        System.out.println("MongoProperties URI = " + mongoProperties.getUri());

        System.out.println("MongoProperties Database = " + mongoProperties.getDatabase());



        System.out.println("Environment lookup:");

        System.out.println(environment.getProperty("spring.data.mongodb.uri"));

        System.out.println();

        System.out.println("All Property Sources:");

        ConfigurableEnvironment env = (ConfigurableEnvironment) environment;

        env.getPropertySources().forEach(ps -> {

            Object value = ps.getProperty("spring.data.mongodb.uri");

            if (value != null) {

                System.out.println(ps.getName() + " -> " + value);

            }

        });



    }
}