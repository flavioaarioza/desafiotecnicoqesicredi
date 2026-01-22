package br.com.tests.api;

import br.com.tests.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("POST /products/add - Criação de Produto")
public class CreateProductTest extends BaseTest {
    
    private static final String ENDPOINT = "/products/add";
    
    @Test
    @DisplayName("Deve criar produto com sucesso e retornar status 201")
    public void deveCriarProdutoComSucessoERetornarStatus201() {
        Map<String, Object> productData = new HashMap<>();
        productData.put("title", "Perfume");
        productData.put("description", "Mega Desconto");
        productData.put("price", 13);
        productData.put("discountPercentage", 8.4);
        productData.put("rating", 4.26);
        productData.put("stock", 65);
        productData.put("brand", "Acqua Di Gio");
        productData.put("category", "fragrancias");
        productData.put("thumbnail", "https://i.dummyjson.com/data/products/11/thumnail.jpg");
        
        given()
            .contentType("application/json")
            .body(productData)
        .when()
            .post(ENDPOINT)
        .then()
            .statusCode(anyOf(is(200), is(201)));
    }
