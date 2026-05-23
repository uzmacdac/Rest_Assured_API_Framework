package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import POJOClasses.Add_Place;
import POJOClasses.Location;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.API_Resources;
import resources.Test_Data_Build;
import resources.Utils;

public class Step_Definitions extends Utils{
	
	RequestSpecification reqSpecBuilder ;
	
	ResponseSpecification resSpecBuilder ;
	
	RequestSpecification res;
	
	Response response;
	
	JsonPath jpath;
	
	static String place_id;
	
	Test_Data_Build data = new Test_Data_Build();

	
	@Given("Add Place Payload with {string} {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {
													
		res = given()
				.log().all()
				.spec(requestSpecification())
				.body(data.addPlacePayload(name, language, address));					
	}
	
	
	@When("user calls {string} with {string} HTTP Request")
	public void user_calls_with_http_request(String api, String httpMethod) {
		
		resSpecBuilder = new ResponseSpecBuilder()
							.expectStatusCode(200)
							.expectContentType(ContentType.JSON)
							.build();
		
		// enum Constructor is called with the value of resource which you pass
		API_Resources resourceAPI = API_Resources.valueOf(api);
		String resourceApi = resourceAPI.getResource(); 
		System.out.println("Resource api : "+resourceApi);
		
		
//					.then()
//						.spec(resSpecBuilder)
//						.body("scope", equalTo("APP"))
//						.header("Server","Apache/2.4.52 (Ubuntu)" )
//						.extract()
//						.response();
		if(httpMethod.equalsIgnoreCase("POST")) {
			response = res.when().post(resourceAPI.getResource());
		}
		else if(httpMethod.equalsIgnoreCase("GET")) {
			response = res.when().get(resourceAPI.getResource());
		}
		else if(httpMethod.equalsIgnoreCase("DELETE")) {
			response = res.when().delete(resourceAPI.getResource());
		}
			
		
		
	}
	
	
	@Then("the api call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
		
		assertEquals(response.getStatusCode(), 200);
		
	   
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String expectedValue) {
	    // String res = response.asString();
	    // jpath = new JsonPath(res);
	    
	    assertEquals(getJsonPath(response, keyValue), expectedValue);
	    
	}
	
	
	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		place_id = getJsonPath(response, "place_id");
	   // reqSpec
		res = given()
				.spec(requestSpecification())
				.queryParam("key", "qaclick123")
				.queryParam("place_id", place_id);
		
		user_calls_with_http_request(resource, "GET");
		String actualName = getJsonPath(response, "name");
		assertEquals(actualName, expectedName);
	}

	@Given("DeletePlace Payload")
	public void delete_place() throws IOException {
		res = given()
				.spec(requestSpecification())
				.body(data.deletePlacePayload(place_id));
	}

	

}
