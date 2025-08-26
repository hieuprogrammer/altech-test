package com.altech;

import com.altech.dto.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import io.restassured.RestAssured;

import java.math.BigDecimal;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ElectrostoreApplicationTest {

    @LocalServerPort
    int port;

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
            .withDatabaseName("electrostore")
            .withUsername("electro")
            .withPassword("electro");

    @DynamicPropertySource
    static void overrideProps(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Test
    void testCreateProductAndBasketFlow() {
        RestAssured.baseURI = "http://localhost:" + port;

    // Create product
    Long productId =
            given().contentType("application/json")
                    .body(new CreateProductDto("TV-001", "Smart TV", "TV", BigDecimal.valueOf(500), 5))
                    .when().post("/api/admin/products")
                    .then().statusCode(201)
                    .body("sku", equalTo("TV-001"))
                    .extract().path("id");

    // Create basket
    String basketId =
            given().when().post("/api/baskets")
                    .then().statusCode(201)
                    .extract().path("id");

    // Add item
    given().contentType("application/json")
            .body(new AddItemDto(productId, 2))
            .when().post("/api/baskets/" + basketId + "/items")
            .then().statusCode(200)
            .body("items.size()", greaterThan(0));

    // Get receipt
    given().when().get("/api/baskets/" + basketId + "/receipt")
            .then().statusCode(200)
            .body("subtotal", notNullValue())
            .body("total", notNullValue());
    }

}
