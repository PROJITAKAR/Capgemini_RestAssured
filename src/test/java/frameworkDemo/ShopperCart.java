package frameworkDemo;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import frameworkPojo.CartProductPojo;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class ShopperCart extends BaseClass{
	
	CartProductPojo product;
	
	
	
	
	@Test(dependsOnMethods = "frameworkDemo.ProductViewActions.fetchAllProducts")
	public void addProductToCart()
	{
		
		product= new CartProductPojo(productId, 1);
		Response res=given()
				.contentType("application/json")
				.auth().oauth2(jwtToken)
				.relaxedHTTPSValidation()
				.pathParam("shopperId",shopperId)
				.baseUri(baseUrl)
				.body(product)
				.when()
				.post("/shoppers/{shopperId}/carts");

		res.then()
		.assertThat().statusCode(anyOf(is(409), is(201)))
		.log().all();
		if(res.statusCode() == 201)
		{
		    itemId = res.path("data.itemId");
		}
	}
	
	@Test(dependsOnMethods = "addProductToCart")
	public void updateProductInCart()
	{
		product.setQuantity(2);
		Response res=given()
				.contentType("application/json")
				.auth().oauth2(jwtToken)
				.relaxedHTTPSValidation()
				.pathParams("shopperId",shopperId,"itemId",itemId)
				.baseUri(baseUrl)
				.body(product)
				.when()
				.put("/shoppers/{shopperId}/carts/{itemId}");

		res.then()
		.assertThat().statusCode(anyOf(is(404), is(200)))
		.log().all();
	}
	
	@Test(dependsOnMethods = "updateProductInCart")
	public void deleteProductInCart()
	{
		Response res=given()
				.contentType("application/json")
				.auth().oauth2(jwtToken)
				.relaxedHTTPSValidation()
				.pathParams("shopperId",shopperId,"productId",productId)
				.baseUri(baseUrl)
				.when()
				.delete("/shoppers/{shopperId}/carts/{productId}");

		res.then()
		.assertThat().statusCode(anyOf(is(404), is(200)))
		.log().all();

	}

}


