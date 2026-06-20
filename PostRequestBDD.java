package com.RestAssuredDemoCaseStudy;




import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostRequestBDD {

    @Test
    public void postRequestBDDTest() {

        RestAssured.baseURI = "https://reqbin.com/echo/post/json";

        JSONObject request = new JSONObject();
        request.put("title", "Test Post");
        request.put("body", "Hello API");
        request.put("userId", 1);

        given()
            .log().all()
            .header("Content-Type", "application/json")
            .body(request.toString())

        .when()
            .post("/posts")

        .then()
            .log().all()
            .statusCode(201)   
            .body("title", equalTo("Test Post"))
            .body("body", equalTo("Hello API"))
            .body("userId", equalTo(1))
            .time(lessThan(5000L));
    }
}