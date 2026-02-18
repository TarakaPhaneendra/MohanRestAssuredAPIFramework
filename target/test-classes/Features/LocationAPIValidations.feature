Feature: Validation of Location API
   Scenario: Verify the location is added successfully by using post call in API
      Given Create api request for adding a location
      When Do Post call with query parameters
      Then Verify status as OK
      And also verify scope as APP