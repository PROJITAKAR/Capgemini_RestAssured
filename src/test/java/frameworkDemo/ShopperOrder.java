package frameworkDemo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

import java.io.FileOutputStream;
import java.io.IOException;

import org.testng.annotations.Test;

import frameworkPojo.AddressPojo;
import frameworkPojo.OrderRequestPojo;
import io.restassured.response.Response;

public class ShopperOrder extends BaseClass{
	AddressPojo address;
	@Test
	public void addAddress()
	{
		address = new AddressPojo(
		        1,
		        "Building 12",
		        "Bengaluru",
		        "India",
		        "Near MG Road Metro",
		        "Projita Kar",
		        "9012345678",
		        "432101",
		        "Karnataka",
		        "MG Road",
		        "HOME"
		);
		Response res=given()
				.contentType("application/json")
				.auth().oauth2(jwtToken)
				.relaxedHTTPSValidation()
				.pathParam("shopperId",shopperId)
				.baseUri(baseUrl)
				.body(address)
			.when()
				.post("/shoppers/{shopperId}/address")
			.then()
				.assertThat().statusCode(201)
				.log().all()
				.extract().response();
		addressId= res.path("data.addressId");
	}
	
	@Test(dependsOnMethods = {"addAddress","frameworkDemo.ShopperCart.addProductToCart"})
	public void placeOrder()
	{
		
		address.setAddressId(addressId);
		OrderRequestPojo order = new OrderRequestPojo(address, "COD");
		
		Response res=given()
				.contentType("application/json")
				.auth().oauth2(jwtToken)
				.relaxedHTTPSValidation()
				.pathParam("shopperId",shopperId)
				.baseUri(baseUrl)
				.body(order)
			.when()
				.post("/shoppers/{shopperId}/orders")
			.then()
				.assertThat().statusCode(anyOf(is(404), is(201)))
				.log().all()
				.extract().response();
		
		orderId= res.path("data.orderId");
	}
	
	@Test(dependsOnMethods = "placeOrder")
	public void generateInvoice() throws IOException
	{
		byte[] pdf=given()
		.contentType("application/json")
		.auth().oauth2(jwtToken)
		.relaxedHTTPSValidation()
		.pathParams("shopperId",shopperId,"orderId",orderId)
		.baseUri(baseUrl)
	.when()
		.get("/shoppers/{shopperId}/orders/{orderId}/invoice")
	.then()
		.assertThat().statusCode(200)
		.log().all()
		.extract()
		.asByteArray();
		
		FileOutputStream fos = new FileOutputStream("src/test/resources/invoice.pdf");
	    fos.write(pdf);
	    fos.close();
		
		
	}
	
	
}
