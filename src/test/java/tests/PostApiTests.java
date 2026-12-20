package tests;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostApiTests extends BaseTest {

    @Test
    public void getExistingPostShouldReturnExpectedData() {
        given()
            .pathParam("id", 1)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", not(isEmptyOrNullString()));
    }

    @Test
    public void getPostsShouldReturnCollection() {
        given()
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0))
            .body("[0].id", notNullValue());
    }

    @Test
    public void createPostShouldReturnCreatedPayload() {
        String requestBody = "{\"title\":\"API test post\",\"body\":\"Created by REST Assured\",\"userId\":1}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("API test post"))
            .body("body", equalTo("Created by REST Assured"))
            .body("userId", equalTo(1))
            .body("id", notNullValue());
    }

    @Test
    public void updatePostShouldReturnUpdatedPayload() {
        String requestBody = "{\"id\":1,\"title\":\"Updated API title\",\"body\":\"Updated body\",\"userId\":1}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("title", equalTo("Updated API title"));
    }

    @Test
    public void deletePostShouldReturnSuccessStatus() {
        given()
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200);
    }

    @Test
    public void getUnknownPostShouldReturnEmptyObject() {
        given()
            .pathParam("id", 999999)
        .when()
            .get("/posts/{id}")
        .then()
            .statusCode(404);
    }
}
