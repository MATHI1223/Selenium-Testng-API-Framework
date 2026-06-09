package api;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseApi {
	
	protected RequestSpecification request;

	public BaseApi(){
		
		RestAssured.baseURI ="https://dummyjson.com";
		
		request = RestAssured.given().header("Content-Type","application/json").header("Accept","application/json");
	}
}
