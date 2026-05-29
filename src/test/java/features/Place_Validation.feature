Feature:Validationg Place API's

@AddPlace
Scenario Outline: Verify if Place is being successfully added using AddPlaceAPI
	Given Add Place Payload with "<name>" "<language>" "<address>"
	When user calls "AddPlaceAPI" with "POST" HTTP Request
	Then the api call is success with status code 200
	And "status" in response body is "OK"
	And "scope" in response body is "APP" 
	And verify place_Id created maps to "<name>" using "GetPlaceAPI"
	
	Examples:
		| name    | language | address           |
		| AAHouse | English  | World Cross Center|
		#| BBHouse | Spanish  | Sea Cross Center  |
		
	
@DeletePlace	 @Regression	
Scenario: Verify that if Delete Place Functionality is working 
	Given DeletePlace Payload 
	When user calls "DeletePlaceAPI" with "POST" HTTP Request  
	Then the api call is success with status code 200
	And "status" in response body is "OK"
	
	
 	