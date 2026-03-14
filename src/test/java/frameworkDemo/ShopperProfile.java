package frameworkDemo;

import org.testng.annotations.Test;

import frameworkPojo.UpdateProfilePojo;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class ShopperProfile extends BaseClass{
	
	UpdateProfilePojo profile;
	HashMap<String,String> map=new HashMap<>();
	
	@Test
	public void getShopperProfile()
	{
		Response res=given()
		.contentType("application/json")
		.auth().oauth2(jwtToken)
		.relaxedHTTPSValidation()
		.pathParam("shopperId",shopperId)
		.baseUri(baseUrl)
	.when()
		.get("/shoppers/{shopperId}")
	.then()
		.assertThat().statusCode(200)
		.log().all()
		.extract().response();
		map= res.path("data");
		System.out.println("Status received => " + res.getStatusLine()); //HTTP/1.1 200
		System.out.println("Response Body is =>  " + res.asString());

	}
	
	@Test
	public void updateShopperProfile()
	{
		profile = new UpdateProfilePojo(
		        map.get("firstName"),
		        map.get("lastName"),
		        map.get("city"),
		        map.get("state"),
		        map.get("country"),
		        9012345678L
		);		
		given()
		.contentType("application/json")
		.auth().oauth2(jwtToken)
		.relaxedHTTPSValidation()
		.pathParam("shopperId",shopperId)
		.baseUri(baseUrl)
		.body(profile)
	.when()
		.patch("/shoppers/{shopperId}")
	.then()
		.assertThat().statusCode(200)
		.log().all();
	}
}
