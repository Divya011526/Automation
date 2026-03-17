package Rest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Day1 {
	
	@Test
	public void createAuthToken() {
		Response res =
		RestAssured
		.given()
		.body("{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}")
		.header("Content-Type","application/json")
		.baseUri("https://restful-booker.herokuapp.com")
		.basePath("/auth")
		.log().all()
		//
		.when()
		.post()
		//
		.then()
		.log().all()
		.statusCode(200)
		.extract().response();
		String token=res.jsonPath().get("token");
		System.out.println("tokeninbhkl---->"+token);
		
	}

}
