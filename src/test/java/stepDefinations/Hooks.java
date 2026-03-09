package stepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	
@Before ("@Deleteplace")
	
	public void beforedeletescenario() throws IOException {
		
		if(Place_stepDefination.PlaceId==null) {
		
		Place_stepDefination ps=new Place_stepDefination();
		
		ps.add_place_payload_with("Rahul", "Hindi", "mumbai");
		ps.user_call_api_with_http_request("AddPlaceAPI", "Post");
		ps.verify_place_id_from_created_maps_with_using("Rahul", "GetPlaceAPI");
		}
		
	}

}
