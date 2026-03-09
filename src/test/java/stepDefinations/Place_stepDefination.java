package stepDefinations;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;
import pojo_class.Addplacepayload;
import pojo_class.Location;
import resources.API_Resources;
import resources.TestDataBuild;
import resources.Utils;

public class Place_stepDefination extends Utils {
	
	RequestSpecification res;
    ResponseSpecification response;
	Response ress;
	static String PlaceId;
	
	TestDataBuild data=new TestDataBuild ();
	
	@Given("Add place payload with {string}{string}{string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {
		
		    

             res= given().spec(requestspecification()).body(data.addPlacePlayload(name,language,address));
	   
	}
	
	
	@When("User call {string} API with http {string} request")
	public void user_call_api_with_http_request(String resources, String method) {
		
		API_Resources resourceAPI=API_Resources.valueOf(resources);
		System.out.println(resourceAPI.getresources());
		
		response	=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		if(method.equalsIgnoreCase("POST")) 
		  ress= res .when().post(resourceAPI.getresources());
	
		else if
			(method.equalsIgnoreCase("GET")) 
			ress= res .when().post(resourceAPI.getresources());
		
		}
	              
	@Then("API call got sucsess with status code {int}")
	public void api_call_got_sucsess_with_status_code(Integer int1) {
		assertEquals(200, ress.getStatusCode());
	   
	}
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String KeyValue, String ExpectedValue) {
		
		assertEquals(getjsonpath(ress,KeyValue),ExpectedValue);
	    
	}
	
	@Then("Verify place_id from created maps with {string} using {string}")
	public void verify_place_id_from_created_maps_with_using(String expectedname, String resource) throws IOException {
	  
		 PlaceId=getjsonpath(ress,"place_id");
		res=given().spec(requestspecification()).queryParam("place_id", PlaceId);
		user_call_api_with_http_request(resource,"GET");
		String actualname=getjsonpath(ress,"name");
		assertEquals(actualname,expectedname);
	}
	
	@Given("Delete place payload")
	public void delete_place_payload() throws IOException {
		
		res=given().spec(requestspecification()).body(data.deletepayload(PlaceId));
	    
	}

}
