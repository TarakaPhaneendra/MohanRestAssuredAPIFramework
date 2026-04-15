package Resources;

import java.util.Arrays;

import io.restassured.specification.RequestSpecification;
import pojoClasses.AddLocation;
import pojoClasses.LocationDetails;

public class Payloads {
	RequestSpecification requestSpecification;
	//PlaceResponse   responseResult;
	String responseResult;
	LocationDetails locationDetails;
	AddLocation addLocation;
	
	
	public LocationDetails addLocationPayload(String name,String phoneNumber,String address) {
	locationDetails = new LocationDetails();
	 addLocation = new AddLocation();
	addLocation.setLat(-50.383494);
	addLocation.setLng(52.427362);
	locationDetails.setLocation(addLocation);
	locationDetails.setAccuracy(50);
	locationDetails.setName(name);
	locationDetails.setPhonenumber(phoneNumber);
	locationDetails.setAddress(address);
	locationDetails.setTypes(Arrays.asList("shoe park","shop"));
	locationDetails.setWebsite("http://google.com");
	locationDetails.setLanguage("French-IN");

	System.out.println(addLocation);
	return locationDetails;

	
	}
	
	
	
	 public String DeleteLocationPayload(String palceID){


	      return "{\n" +
	              "    \"place_id\":\""+palceID+"\"\n" +
	              "}\n"  ;


	    }
}
