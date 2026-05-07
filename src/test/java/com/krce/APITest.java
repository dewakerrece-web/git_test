package com.krce;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;
public class APITest {
    @Test
    public void apiTest(){
         given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users/2")
                .then()
                .statusCode(200)
                 .body("id",equalTo(2));
    }
}

