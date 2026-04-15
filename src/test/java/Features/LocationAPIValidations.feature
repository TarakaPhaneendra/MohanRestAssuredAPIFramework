Feature: Validation of Location API

      
   @P1 @AddLocation 
   Scenario Outline: Verify the location is added successfully using different test data
      Given Create api request with "<name>" "<phone number>" "<address>" for adding a location
      When perform "locationDetails" with "Post" call with query parameters
      Then Verify "status" as "OK"
      And Verify "scope" as "APP"
      
      Examples:
        |name|phone number|address|
        |Mohan|8309097506|Bengaluru|
#        |Vinod|8309097523|TamilNadu|
#        |Murali|8309096876|Andhra Pradesh|
        
    
   @DeleteLocation
    Scenario: Verify location is deleted successfully
      Given provide DeletePlace payload
      When perform "deleteLocation" with "DELETE" call with query parameters
      Then Api response got success with status code 200
      Then Verify "status" as "OK"

