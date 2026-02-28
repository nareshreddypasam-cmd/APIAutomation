package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GetBookingIdsTests extends BaseTest {

    @Test(enabled=false)
    public void getBookingIdsWithoutFilterTest() {
    	
    	
    
    
        // Get response with booking ids
        Response response = RestAssured.given(spec).get("/booking");
        response.print();

        // Verify response 200
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it's not");

        // Verify at least 1 booking id in response

        //List<Integer> bookingIds = response.jsonPath().getList("bookingid");
        //Assert.assertFalse(bookingIds.isEmpty(), "List of bookingIds is empty, but it shouldn't be");
    }

    @Test(enabled=true)
    public void getBooingIsWithFilterTest() {
        // add query parameter to spec
    	 Response response = RestAssured.given(spec)
    	            .queryParam("firstname", "Jim")
    	            .queryParam("lastname", "Brown")
    	            .get("/booking");
    	 
    	 response.print();
    	 
    	 List<Integer> bookingIds = response.jsonPath().getList("bookingid");

    	    System.out.println("All Booking IDs: " + bookingIds);
    	    System.out.println("First Booking ID: " + bookingIds.get(0));
    	    System.out.println("Total Bookings: " + bookingIds.size());

    	    // Assertion
    	    Assert.assertTrue(bookingIds.size() > 0);
    	}
    }

