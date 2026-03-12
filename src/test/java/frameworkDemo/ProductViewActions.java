package frameworkDemo;

import static io.restassured.RestAssured.given;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class ProductViewActions extends BaseClass{
	
	@Test
	public void fetchAllProducts() throws IOException
	{
		Response res=given()
		.contentType("application/json")
		.auth().oauth2(jwtToken)
		.relaxedHTTPSValidation()
		.queryParam("zoneId", "alpha")
		.baseUri(baseUrl)
		.when()
		.get("/products");
		
//		List<Integer> productIds= res.jsonPath().getList("data.productId");
		List<Integer> productIds= res.path("data.productId");
		List<Integer> qt= res.path("data.quantity");
		productId = productIds.get(0);
		quantity = qt.get(0);
		
		FileWriter file = new FileWriter("src/test/resources/response.json");
		file.write(res.asPrettyString());
		file.close();
		res.prettyPrint();
		res.then()
		.assertThat().statusCode(200);
	}

}
