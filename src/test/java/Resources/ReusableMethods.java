package Resources;

import static org.hamcrest.Matchers.equalTo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ReusableMethods {
RequestSpecification requestSpecification;
ResponseSpecification responseSpecification;

public RequestSpecification getRequestSpecification() throws Exception {
	PrintStream logger = new PrintStream(new FileOutputStream("outputfile.txt"));
	 requestSpecification = new RequestSpecBuilder().setBaseUri(getValueFromPropertyFile("BaseURL"))
	.addQueryParam("key","qaclick123").addHeader("Content-Type","application/json")
	.addFilter(RequestLoggingFilter.logRequestTo(logger))
	.addFilter((ResponseLoggingFilter.logResponseTo(logger)))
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

public static String getValueFromPropertyFile(String key) throws Exception {
	
	Properties properties = new Properties();
	FileInputStream fisObj = new FileInputStream("./src/test/java/Resources/config.properties");
	properties.load(fisObj);
	String value = properties.getProperty(key);
	return value;
}
}
