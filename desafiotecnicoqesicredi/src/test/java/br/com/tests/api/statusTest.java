package br.com.tests.api;

import br.com.tests.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes de Status da Aplicação")
public class TestStatusTest extends BaseTest {
    
    private static final String ENDPOINT = "/test";
    
    @Test
    @DisplayName("GET /test - Deve retornar status 200 OK")
    public void deveRetornarStatus200() {
        given()
            .spec(requestSpec)
        .when()
            .get(ENDPOINT)
        .then()
            .statusCode(200);
    }
}