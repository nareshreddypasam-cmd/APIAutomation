package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
public class HealthCheckTest extends BaseTest {

    @Test
    public void healthCheckTest() {
        given().
                spec(spec).
                when().
                get("/ping").
                then().
                assertThat().
                statusCode(201);
    }

    @Test(enabled=false)
    public void headersAndCookiesTest() {
    	
    	//you can create header(another way to add header in our request)
        Header someHeader = new Header("some_name", "some_value");
        spec.header(someHeader);

        
        //you can create cookie(another way to create  cookie in our request)
        Cookie someCookie = new Cookie.Builder("some_cookie", "some_value").build();
        spec.cookie(someCookie);

        
        Response response = RestAssured.given(spec).
                cookie("Test cookie name", "Test cookie value").
                header("Test header name", "Test header value").log().all().get("/ping");
        
        response.print();
        
        String contentTypeHeader = response.getHeader("Content-Type");

        // Get headers
        Headers headers = response.getHeaders();
        System.out.println("Headers: " + headers);

        Header serverHeader1 = headers.get("Server");
        System.out.println(serverHeader1.getName() + ": " + serverHeader1.getValue());

        String serverHeader2 = response.getHeader("Server");
        System.out.println("Server: " + serverHeader2);

        // Get cookies
        Cookies cookies = response.getDetailedCookies();
        System.out.println("Cookies: " + cookies);

    }
}
