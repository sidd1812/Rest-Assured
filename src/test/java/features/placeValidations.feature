Feature:Validating place API's

@Addplace
Scenario Outline:Verify place is sucessfully added using AddPlace API

Given Add place payload with "<name>""<language>""<address>"
When User call "AddPlaceAPI" API with http "Post" request
Then API call got sucsess with status code 200
And "status" in response body is "OK"
And "scope" in response body is "APP"
And Verify place_id from created maps with "<name>" using "GetPlaceAPI"

Examples:
     |name| language| address|
     |ABC| Spanish| London|
   
   
   
     
@Deleteplace   
Scenario: Verify Delete place functionality 

Given Delete place payload
When User call "DeletePlaceAPI" API with http "Post" request
Then API call got sucsess with status code 200
And "status" in response body is "OK"