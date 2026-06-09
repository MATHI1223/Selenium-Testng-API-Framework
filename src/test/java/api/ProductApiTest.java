package api;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class ProductApiTest {

	
	ProductApi api = new ProductApi();
	
	@Test
	public void verifyProduts() {
		
		Response response = api.getProducts();
		
		System.out.println("String Code ="+response.statusCode());
		System.out.println("Total Products = " + response.jsonPath().getList("products").size());
		
		Assert.assertEquals(response.statusCode(), 200);
		
	}
	
	@Test
	
	public void verifySingleProduct() {
		
		Response response = api.getSingleProduct();
		
		System.out.println("String Code ="+response.statusCode());

		System.out.println("Product Name = "+response.jsonPath().getString("title"));
		
		System.out.println("Price = "+response.jsonPath().getDouble("price"));
		
		Assert.assertEquals(response.statusCode(),200);
		
		Assert.assertEquals(response.jsonPath().getInt("id"),1);
		
		Assert.assertEquals(response.jsonPath().getString("title"), "Essence Mascara Lash Princess");
	}
	
	
}
