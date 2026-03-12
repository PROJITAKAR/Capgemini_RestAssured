package frameworkDemo;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.BeforeClass;

import frameworkPojo.ShopperLoginPojo;
import io.restassured.response.Response;

public class BaseClass {

	public final static String baseUrl = "https://www.shoppersstack.com/shopping";
	public static String jwtToken;
	public static int shopperId;
	public static int productId;
	public static int itemId;
	public static int quantity;
	public static int orderId;
	public static int addressId;
	@BeforeClass
	public void loginTest() {
//		HashMap<String, Object> body = new HashMap<>();
//		body.put("email", "karprojita@gmail.com");
//		body.put("password", "Pro@1234");
//		body.put("role", "SHOPPER");
		
		ShopperLoginPojo data= new ShopperLoginPojo("karprojita@gmail.com","Pro@1234","SHOPPER");

		Response res = given().contentType("application/json").relaxedHTTPSValidation().body(data).baseUri(baseUrl)
				.when().post("/users/login");

		res.then().assertThat().statusCode(200).log().all();

		jwtToken = res.path("data.jwtToken");
		shopperId = res.path("data.userId");
	}

}
