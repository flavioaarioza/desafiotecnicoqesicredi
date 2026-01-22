package br.com.tests.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    
    protected static RequestSpecification requestSpec;
    
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://dummyjson.com";
        
        requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://dummyjson.com")
                .setContentType("application/json")
                .build();
    }
}