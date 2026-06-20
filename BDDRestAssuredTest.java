package com.RestAssuredDemo;

import org.json.JSONObject;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BDDRestAssuredTest {

    @BeforeClass
    public void setup() {
        // Set base URI (stable API)
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testPostRequestBDD() {

        System.out.println("=== BDD APPROACH ===\n");

        // Create JSON body
        JSONObject requestBody = new JSONObject();
        requestBody.put("title", "Test Post BDD");
        requestBody.put("body", "This is a test post body using BDD");
        requestBody.put("userId", 2);

        System.out.println("Request Body: " + requestBody.toString());

        // BDD Test
        given()
            .log().all()
            .header("Content-Type", "application/json")
            .body(requestBody.toString())

        .when()
            .post("/posts")

        .then()
            .log().all()
            .statusCode(201)
            .statusLine(containsString("201"))
            .contentType("application/json")
            .body("title", equalTo("Test Post BDD"))
            .body("body", equalTo("This is a test post body using BDD"))
            .body("userId", equalTo(2))
            .body("id", notNullValue())
            .time(lessThan(5000L));

        System.out.println();
    }
}
