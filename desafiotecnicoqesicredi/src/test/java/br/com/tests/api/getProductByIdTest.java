package br.com.tests.api;

import br.com.tests.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GET /products/{id} - Buscar Produto por ID")
public class GetProductByIdTest extends BaseTest {
    
    private static final String ENDPOINT = "/products";
    
    @Test
    @DisplayName("Deve retornar produto com ID correto")
    public void deveRetornarProdutoComIdCorreto() {
        int productId = 1;
        
        given()
        .when()
            .get(ENDPOINT + "/" + productId)
        .then()
            .statusCode(200)
            .body("id", equalTo(productId));
    }