package br.com.tests.api;

import br.com.tests.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GET /auth/products - Buscar Produtos com Autenticação")
public class AuthenticatedProductsTest extends BaseTest {
    
    private static final String ENDPOINT_LOGIN = "/auth/login";
    private static final String ENDPOINT_PRODUCTS = "/auth/products";
    private static String authToken;

    @BeforeAll
    public static void authenticate() {
        Map<String, String> loginData = new HashMap<>();
        loginData.put("username", "emilys");
        loginData.put("password", "emilyspass");
        
        Response response = given()
            .contentType("application/json")
            .body(loginData)
        .when()
            .post(ENDPOINT_LOGIN)
        .then()
            .statusCode(200)
            .extract()
            .response();
        
        authToken = response.path("token");
        System.out.println("Token obtido para autenticação: " + authToken);
    }

    @Test
        @DisplayName("Deve retornar lista de produtos")
        public void deveRetornarListaDeProdutos() {
            given()
                .header("Authorization", "Bearer " + authToken)
                .contentType("application/json")
            .when()
                .get(ENDPOINT_PRODUCTS)
    }
}