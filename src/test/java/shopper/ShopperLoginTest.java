package shopper;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class ShopperLoginTest {
	private final static String baseUrl="https://www.shoppersstack.com/shopping";
	private static String jwtToken;
	private static int shopperId;
	
	
	@Test
	public void loginTest()
	{
		HashMap<String, Object> body = new HashMap<>();
		body.put("email", "karprojita@gmail.com");
		body.put("password", "Pro@1234");
		body.put("role", "SHOPPER");
		
		Response res=given()
			.contentType("application/json")
			.relaxedHTTPSValidation()
			.body(body)
			.baseUri(baseUrl)
		.when()
			.post("/users/login");
		
		res.then()
			.assertThat().statusCode(200)
			.log().all();
		
//	    System.out.println(res.prettyPrint());

//		jwtToken=res.jsonPath().getString("data.jwtToken");
//		shopperId=res.jsonPath().getInt("data.userId");
	    
		jwtToken = res.path("data.jwtToken");
	    shopperId = res.path("data.userId");
	}
	
	@Test(dependsOnMethods = "loginTest"
//			,invocationCount = 5
//			,enabled=false
			)
	public void getShopperProfile()
	{
		given()
		.contentType("application/json")
		.auth().oauth2(jwtToken)
		.relaxedHTTPSValidation()
		.pathParam("shopperId",shopperId)
		.baseUri(baseUrl)
	.when()
		.get("/shoppers/{shopperId}")
	.then()
		.assertThat().statusCode(200)
		.log().all();
		
	}
}
