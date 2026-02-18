package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Arrays;

import org.junit.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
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
	AddLocation addLocation;
	JsonPath js;
	@Given("Create api request for adding a location")
	public void create_api_request_for_adding_a_location() {
		RestAssured.baseURI="https://rahulshettyacademy.com";
		locationDetails = new LocationDetails();
		 addLocation = new AddLocation();
		addLocation.setLat(-50.383494);
		addLocation.setLng(52.427362);
		locationDetails.setLocation(addLocation);
		locationDetails.setAccuracy(50);
		locationDetails.setName("Richmond Circle Banglore");
		locationDetails.setPhonenumber("(+91) 983 893 1234");
		locationDetails.setAddress("10th cross, Bengaluru");
		locationDetails.setTypes(Arrays.asList("shoe park","shop"));
		locationDetails.setWebsite("http://google.com");
		locationDetails.setLanguage("French-IN");

		System.out.println(addLocation);

		 requestSpecification = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.addQueryParam("key","qaclick123").addHeader("Content-Type","application/json")
		.setContentType(ContentType.JSON).build();

		 responseSpecification = new ResponseSpecBuilder().expectStatusCode(200)
		.expectBody("scope",equalTo("APP")).expectHeader("Connection","Keep-Alive").expectContentType(ContentType.JSON).build();

		
	}

	@When("Do Post call with query parameters")
	public void do_post_call_with_query_parameters() {
		responseResult = given().log().all().spec(requestSpecification).body(locationDetails)
				.when().post("/maps/api/place/add/json")
				.then().spec(responseSpecification).
				//extract().response().as(PlaceResponse.class);
				extract().response().asString();
System.out.println("Values fetched from response by using jsonpath");
			js=new JsonPath(responseResult);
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

}
