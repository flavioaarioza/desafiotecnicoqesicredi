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

@DisplayName("Buscar usuário para Autenticação")
public class SearchUserAuthenticationTest extends BaseTest {
    
    private static final String ENDPOINT_USERS = "/users";
    private static final String ENDPOINT_SEARCH = "/users/search";
    
    @Test
    @DisplayName("Deve buscar usuário por username 'atuny0'")
    public void deveBuscarUsuarioPorUsernameAtuny0() {
        Response response = given()
            .queryParam("q", "atuny0")
        .when()
            .get(ENDPOINT_SEARCH)
        .then()
            .statusCode(200)
            .extract()
            .response();
        
        List<Map<String, Object>> users = response.path("users");
        
        assertFalse(users.isEmpty(), "Deve retornar ao menos um usuário");
        
        // Buscar o usuário específico na lista
        Map<String, Object> user = users.stream()
            .filter(u -> "atuny0".equals(u.get("username")))
            .findFirst()
            .orElse(null);