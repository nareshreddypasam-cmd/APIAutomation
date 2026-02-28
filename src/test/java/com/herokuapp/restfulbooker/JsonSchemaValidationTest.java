package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class JsonSchemaValidationTest extends BaseTest {

    @Test
    public void validateResponseWithJsonSchema() {
        Bookingdates bookingdates = new Bookingdates("2024-07-01", "2024-07-15");
        Booking booking = new Booking("Nadiia", "Semenenko", 200, false, bookingdates, "Baby crib");

        Response response = RestAssured
                .given(spec)
                .contentType(ContentType.JSON)
                .body(booking)
                .post("/booking")
                .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Nadiia"))
                .extract().response();

        response.prettyPrint();

        // Optional debug: should not print null
        System.out.println(getClass().getClassLoader().getResource("schema.json"));

        response.then()
                .body(matchesJsonSchemaInClasspath("schema.json"));

        System.out.println("JSON Schema validation passed!");
    }
}
