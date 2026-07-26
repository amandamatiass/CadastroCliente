package br.com.amanda;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;

@QuarkusTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ClienteResourceTest {

    static Long idCriado;

    @Test
    @Order(1)
    public void deveCadastrarCliente() {
        String email = "cliente.teste." + System.currentTimeMillis() + "@exemplo.com";
        String payload = """
    {
      "nome": "Cliente Teste",
      "email": "%s",
      "telefone": "63999990000"
    }
    """.formatted(email);

        idCriado = given()
                .contentType("application/json")
                .body(payload)
                .when().post("/api/clientes")
                .then()
                .statusCode(201)
                .body("nome", equalTo("Cliente Teste"))
                .extract().jsonPath().getLong("id");
    }

    @Test
    @Order(2)
    public void deveListarClientes() {
        given()
                .when().get("/api/clientes")
                .then()
                .statusCode(200)
                .body("$", not(empty()));
    }

    @Test
    @Order(3)
    public void deveBuscarClientePorId() {
        given()
                .when().get("/api/clientes/" + idCriado)
                .then()
                .statusCode(200)
                .body("id", equalTo(idCriado.intValue()));
    }

    @Test
    @Order(4)
    public void deveAtualizarCliente() {
        String payload = """
            {
              "nome": "Cliente Teste Atualizado",
              "email": "cliente.teste@exemplo.com",
              "telefone": "63999990000"
            }
            """;

        given()
                .contentType("application/json")
                .body(payload)
                .when().put("/api/clientes/" + idCriado)
                .then()
                .statusCode(200)
                .body("nome", equalTo("Cliente Teste Atualizado"));
    }

    @Test
    @Order(5)
    public void deveRetornar404ParaClienteInexistente() {
        given()
                .when().get("/api/clientes/999999")
                .then()
                .statusCode(404);
    }

    @Test
    @Order(6)
    public void deveExcluirCliente() {
        given()
                .when().delete("/api/clientes/" + idCriado)
                .then()
                .statusCode(204);
    }
}