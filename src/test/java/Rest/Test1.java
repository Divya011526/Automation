package Rest;

import io.restassured.RestAssured;
import org.testng.annotations.Test;


public class Test1 {

	@Test
	public void addOnmethod() {
		// TODO Auto-generated method stub
       RestAssured
        .given()
        .queryParam("key", "qaclick123")
        .header("Content-Type","application/json")
        .baseUri("https://rahulshettyacademy.com")
       .body("{\r\n"
       		+ "  \"location\": {\r\n"
       		+ "    \"lat\": -38.383494,\r\n"
       		+ "    \"lng\": 33.427362\r\n"
       		+ "  },\r\n"
       		+ "  \"accuracy\": 50,\r\n"
       		+ "  \"name\": \"Frontline house\",\r\n"
       		+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
       		+ "  \"address\": \"29, side layout, cohen 09\",\r\n"
       		+ "  \"types\": [\r\n"
       		+ "    \"shoe park\",\r\n"
       		+ "    \"shop\"\r\n"
       		+ "  ],\r\n"
       		+ "  \"website\": \"http://google.com\",\r\n"
       		+ "  \"language\": \"French-IN\"\r\n"
       		+ "}\r\n"
       		+ "")
       .when()
       .post("/maps/api/place/add/json")
       .then().log().all()
       .statusCode(200);
       }

}
