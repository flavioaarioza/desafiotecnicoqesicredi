package br.com.tests.api;

import br.com.tests.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GET /products - Buscar Todos os Produtos")
public class GetAllProductsTest extends BaseTest {
    
    private static final String ENDPOINT = "/products";

    @Test
    @DisplayName("Deve retornar lista de produtos")
    public void deveRetornarListaDeProdutos() {
        given()
        .when()
            .get(ENDPOINT)
        .then()
            .statusCode(200)
            .body("products", notNullValue())
            .body("products", instanceOf(List.class))
            .body("products", not(empty()));
    }