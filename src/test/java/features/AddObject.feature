Feature: validating add macbook API

Scenario:Verify macbook sucessfully add

Given Add macbook playload with "<name>" "<model>"
When Users call "AddmacbookAPI" API with http "Post" request
Then Verify status code is 200
And Verify name from created mackbook with "<name>" using "GetmacbookAPI"

Examples:
  
  |name|model|
  |Macbook pro 17|Intel core i10|
