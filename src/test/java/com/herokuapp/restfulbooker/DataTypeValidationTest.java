package com.herokuapp.restfulbooker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class DataTypeValidationTest extends BaseTest {

    @Test
    public void validateResponseDataTypes() {

        // ───────────────────────────────────────────
        // STEP 1: Create request body using POJOs
        // ───────────────────────────────────────────
        Bookingdates bookingdates = new Bookingdates("2024-07-01", "2024-07-15");
        Booking booking = new Booking("Nadiia", "Semenenko", 200, false, bookingdates, "Baby crib");

        // ───────────────────────────────────────────
        // STEP 2: Send POST request and get response
        // ───────────────────────────────────────────
        Response response = RestAssured
                .given(spec)
                .contentType(ContentType.JSON)
                .body(booking)
                .post("/booking");

        response.prettyPrint(); // prints nicely formatted JSON in console

        // ───────────────────────────────────────────────────────────────────
        // STEP 3: DATA TYPE VALIDATION using JsonPath + Hamcrest instanceOf()
        //
        // What is instanceOf()?
        // → It checks whether a field's value belongs to the expected Java type
        // → instanceOf(String.class)  → expects a text value   e.g. "Nadiia"
        // → instanceOf(Integer.class) → expects a whole number e.g. 200
        // → instanceOf(Boolean.class) → expects true or false
        // ───────────────────────────────────────────────────────────────────
        JsonPath json = response.jsonPath();

        System.out.println("===== DATA TYPE VALIDATION =====");

        // bookingid → should be Integer  (e.g. 1234)
        assertThat("bookingid should be Integer",
                json.get("bookingid"), instanceOf(Integer.class));

        // firstname → should be String   (e.g. "Nadiia")
        assertThat("firstname should be String",
                json.get("booking.firstname"), instanceOf(String.class));

        // lastname → should be String    (e.g. "Semenenko")
        assertThat("lastname should be String",
                json.get("booking.lastname"), instanceOf(String.class));

        // totalprice → should be Integer (e.g. 200)
        assertThat("totalprice should be Integer",
                json.get("booking.totalprice"), instanceOf(Integer.class));

        // depositpaid → should be Boolean (e.g. false)
        assertThat("depositpaid should be Boolean",
                json.get("booking.depositpaid"), instanceOf(Boolean.class));

        // checkin → should be String     (e.g. "2024-07-01")
        assertThat("checkin should be String",
                json.get("booking.bookingdates.checkin"), instanceOf(String.class));

        // checkout → should be String    (e.g. "2024-07-15")
        assertThat("checkout should be String",
                json.get("booking.bookingdates.checkout"), instanceOf(String.class));

        // additionalneeds → should be String (e.g. "Baby crib")
        assertThat("additionalneeds should be String",
                json.get("booking.additionalneeds"), instanceOf(String.class));

        System.out.println("✅ All data type validations passed!");

        // ───────────────────────────────────────────────────────────────────
        // STEP 4: Also print actual types so students can see in console
        // ───────────────────────────────────────────────────────────────────
        System.out.println("\n===== ACTUAL TYPES IN RESPONSE =====");
        System.out.println("bookingid        → " + json.get("bookingid").getClass().getSimpleName());
        System.out.println("firstname        → " + json.get("booking.firstname").getClass().getSimpleName());
        System.out.println("lastname         → " + json.get("booking.lastname").getClass().getSimpleName());
        System.out.println("totalprice       → " + json.get("booking.totalprice").getClass().getSimpleName());
        System.out.println("depositpaid      → " + json.get("booking.depositpaid").getClass().getSimpleName());
        System.out.println("checkin          → " + json.get("booking.bookingdates.checkin").getClass().getSimpleName());
        System.out.println("checkout         → " + json.get("booking.bookingdates.checkout").getClass().getSimpleName());
        System.out.println("additionalneeds  → " + json.get("booking.additionalneeds").getClass().getSimpleName());
    }
}