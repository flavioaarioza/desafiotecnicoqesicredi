package br.com.tests.api;

import br.com.tests.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Extração e Utilização de Token")
public class TokenExtractionTest extends BaseTest {
    
    private static final String ENDPOINT_LOGIN = "/auth/login";
    
    @Test
    @DisplayName("Deve extrair token após autenticação")
    public void deveExtrairTokenAposAutenticacao() {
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
        
        String token = response.path("token");
        String refreshToken = response.path("refreshToken");
        
        System.out.println("Token: " + token);
;
    }