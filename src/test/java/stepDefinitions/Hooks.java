package stepDefinitions;

import io.cucumber.java.Before;

public class Hooks {

    @Before("@DeleteLocation")

    public void beforeDeleteSceanario() throws Exception {

      StepDefinition obj = new StepDefinition();  
        if(StepDefinition.placeId == null){
            obj.create_api_request_with_for_adding_a_location("Mohan","8309097506","Bengaluru");
            obj.perform_with_call_with_query_parameters("addLocation","Post");
        }
     
    }



}
