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
	Response responseResult;
	LocationDetails locationDetails;
	AddLocation addLocation;
	JsonPath js;
	Payloads payloadObj = new Payloads();
	ReusableMethods  reusableMethods = new ReusableMethods();
	
	@Given("Create api request for adding a location")
	public void create_api_request_for_adding_a_location() {

		 requestSpecification = reusableMethods.getRequestSpecification();

		 responseSpecification = reusableMethods.getResponseSpecification();
		  locationDetails = payloadObj.addLocationPayload("TestName","9999999999","TestAddress");
	}

	@When("Do Post call with query parameters")
	public void do_post_call_with_query_parameters() {
		responseResult = given().log().all().spec(requestSpecification).body(locationDetails)
				.when().post("/maps/api/place/add/json")
				.then().spec(responseSpecification).
				//extract().response().as(PlaceResponse.class);
				extract().response();
System.out.println("Values fetched from response by using jsonpath");
js = new JsonPath(responseResult.asString());
	}

	

	@Then("Verify status as OK")
	public void verify_status_as_ok() {
		String actualStatus = js.getString("status");
		Assert.assertEquals("Status is not correct in response", actualStatus,"OK");
	}

	@And("also verify scope as APP")
	public void also_verify_scope_as_app() {
	   String actualScope = js.getString("scope");
	   Assert.assertEquals("Scope is not correct in response", actualScope,"APP");
	}

	@Given("Create api request with {string} {string} {string} for adding a location")
	public void create_api_request_with_for_adding_a_location(String name, String pnoneNumber, String address) {

	    requestSpecification = reusableMethods.getRequestSpecification();
	    responseSpecification = reusableMethods.getResponseSpecification();
	  locationDetails = payloadObj.addLocationPayload(name,pnoneNumber,address);
	}
	@When("perform {string} with {string} call with query parameters")
	public void perform_with_call_with_query_parameters(String typeOfRequest, String httpMethod) {
		if(httpMethod.equalsIgnoreCase("GET")) {
			responseResult = given().log().all().spec(requestSpecification).body(locationDetails)
					.when().get("/maps/api/place/add/json")
					.then().spec(responseSpecification).
					//extract().response().as(PlaceResponse.class);
					extract().response();
		}
		else if(httpMethod.equalsIgnoreCase("POST")) {
			responseResult = given().log().all().spec(requestSpecification).body(locationDetails)
					.when().post("/maps/api/place/add/json")
					.then().spec(responseSpecification).
					//extract().response().as(PlaceResponse.class);
					extract().response();
		}
//		responseResult = given().log().all().spec(requestSpecification).body(locationDetails)
//				.when().post("/maps/api/place/add/json")
//				.then().spec(responseSpecification).
//				//extract().response().as(PlaceResponse.class);
//				extract().response().asString();
//System.out.println("Values fetched from response by using jsonpath");
//			js=new JsonPath(responseResult);
	}
	
	
	
	
	
	
	 @Then("Verify {string} as {string}")
	    public void verifyAs(String key, String expectedValue) {
	       Assert.assertEquals(reusableMethods.getValueOfKeyInResponse(responseResult, key), expectedValue);
	    }

}
