package stepDefinitions;

import org.junit.Assert;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.cucumber.java.en.Given;
import Resources.Payloads;
import Resources.ReusableMethods;
import io.cucumber.java.en.*;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojoClasses.AddLocation;
import pojoClasses.LocationDetails;

public class StepDefinition {
	ResponseSpecification responseSpecification;
	RequestSpecification requestSpecification;
	//PlaceResponse   responseResult;
	String responseResult;
	LocationDetails locationDetails;
	LocationDetails addLocation;
	JsonPath js;
	Payloads payloadObj = new Payloads();
	ReusableMethods  reusableMethods = new ReusableMethods();
	 
	Response responseObject;
	

	@Given("Create api request with {string} {string} {string} for adding a location")
	public void create_api_request_with_for_adding_a_location(String name, String phoneNumber, String address) throws Exception {

		addLocation =payloadObj.addLocationPayload(name,phoneNumber,address);
	        requestSpecification = given().log().all().spec(reusableMethods.getRequestSpecification()).body(addLocation);
	   
	}
	@When("perform {string} with {string} call with query parameters")
	public void perform_with_call_with_query_parameters(String typeOfRequest, String httpMethod) {
		if(httpMethod.toUpperCase().contains("GET"))
            responseObject = requestSpecification.when().get("/maps/api/place/get/json");
        else if(httpMethod.toUpperCase().contains("POST")) {
            responseObject = requestSpecification.when().post("/maps/api/place/add/json");

            System.out.println(responseObject.asString());

        }
	
	}
	
	
	
	
	 @Then("Verify {string} as {string}")
	    public void verifyAs(String key, String expectedValue) {
	       Assert.assertEquals(reusableMethods.getValueOfKeyInResponse(responseObject, key), expectedValue);
	    }

}
