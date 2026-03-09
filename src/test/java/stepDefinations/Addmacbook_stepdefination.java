package stepDefinations;

import io.cucumber.java.en.*;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.API_Resources;
import resources.TestDataBuild;
import resources.Utils;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.IOException;

public class Addmacbook_stepdefination extends Utils {
	
	RequestSpecification res;
    ResponseSpecification response;
	Response ress;
	static String Id;
	
	TestDataBuild data=new TestDataBuild ();
	
	@Given("Add macbook playload with {string} {string}")
	public void add_macbook_playload_with(String name, String model) throws IOException {
		
	
		
		res=given().spec(requestspecification()).body(data.addmacbookpayload(name,model));
	   
		
	}
	@When("Users call {string} API with http {string} request")
	public void users_call_api_with_http_request(String resources, String method) {
	  
		API_Resources resourceAPI=API_Resources.valueOf(resources);
		System.out.println(resourceAPI.getresources());
		
		response	=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		if(method.equalsIgnoreCase("POST")) {
		  ress= res .when().post(resourceAPI.getresources());
		}
		else if
			(method.equalsIgnoreCase("GET")) {
			ress= res .when().get(resourceAPI.getresources());
		}
		}
	
	@Then("Verify status code is {int}")
	public void verify_status_code_is(Integer int1) {
		
		assertEquals(200, ress.getStatusCode());
	    
	}
	
	
	@Then("Verify name from created mackbook with {string} using {string}")
	public void verify_name_from_created_mackbook_with_using(String expectedname, String resource) throws IOException {
		
		 Id=getjsonpath(ress,"id");
		 System.out.println(Id);
			res=given().spec(requestspecification()).pathParam("id",Id);
			users_call_api_with_http_request(resource, "GET");
			String actualname=getjsonpath(ress,"name");
			System.out.println(actualname);
			assertEquals(actualname,expectedname);
	    
	}
	
	
	


}
