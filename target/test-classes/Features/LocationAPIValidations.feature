Feature: Validation of Location API

      
      
   Scenario Outline: Verify the location is added successfully using different test data
      Given Create api request with "<name>" "<phone number>" "<address>" for adding a location
      When perform "locationDetails" with "Post" call with query parameters
      Then Verify "status" as "OK"
      And Verify "scope" as "APP"
      
      Examples:
        |name|phone number|address|
        |Mohan|8309097506|Bengaluru|
        |Vinod|8309097523|TamilNadu|
        |Murali|8309096876|Andhra Pradesh|
        
    
   
   Scenario: Verify the location is added successfully by using post call in API
      Given Create api request for adding a location
      When Do Post call with query parameters
      Then Verify status as OK
      And also verify scope as APP    