package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		// write that give you place_id 
		// Execute code only when place_id is null
		Step_Definitions step = new Step_Definitions();
		if(Step_Definitions.place_id==null) {
			step.add_place_payload_with("Priyanka", "Marathi", "Asia");
			step.user_calls_with_http_request("AddPlaceAPI", "POST");
			step.verify_place_id_created_maps_to_using("Priyaka", "GetPlaceAPI");
		}
		

	}
	
	
}
