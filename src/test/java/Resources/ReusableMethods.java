package Resources;

import static org.hamcrest.Matchers.equalTo;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReusableMethods {
RequestSpecification requestSpecification;
ResponseSpecification responseSpecification;

public RequestSpecification getRequestSpecification() {
	 requestSpecification = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
	.addQueryParam("key","qaclick123").addHeader("Content-Type","application/json")
	.setContentType(ContentType.JSON).build();
	 return requestSpecification;
}

public ResponseSpecification getResponseSpecification() {
	 responseSpecification = new ResponseSpecBuilder().expectStatusCode(200)
	.expectBody("scope",equalTo("APP")).expectHeader("Connection","Keep-Alive").expectContentType(ContentType.JSON).build();
     return responseSpecification;
}



public String getValueOfKeyInResponse(Response res, String key){

    JsonPath js = new JsonPath(res.asString());
    return  js.get(key).toString();

}
}
