package com.herokuapp.restfulbooker;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TokenManager {
	
	
	private static String accessToken; //where we store our token //it is shared across all the tests
	private static long tokenFetchedAt;
	private static final long Token_ExpiryMS=25*60*1000;//Token expires in 30 mins 
	
	public static String getToken() {
		if(isTokenExpired()){
			System.out.println("Token is expired and fecthing new token");
			fetchNewToken();
		}
	return accessToken;
	}
	
	private static  boolean isTokenExpired() {
		if(accessToken==null) 	// we dont have a token at 
		return true; //it is okay to excute the code
		long elapsed = System.currentTimeMillis()-tokenFetchedAt; //9
		System.currentTimeMillis();
		return elapsed>=Token_ExpiryMS;
	}
	
	private static void fetchNewToken() {
		
		Response Response =RestAssured.given().baseUri("authserver").contentType("application/json").
		formParam("granttype", "client_credentials").formParam("client_id","").
		formParam("clientSecret", "").formParam("scope","").formParam("redirecturl", "").when().post("/oauth/tokne")
		.then().statusCode(200).extract().response();

		accessToken =Response.jsonPath().get("token");
	
		tokenFetchedAt=System.currentTimeMillis(); // 9 
			
	}
	
	
	

}
