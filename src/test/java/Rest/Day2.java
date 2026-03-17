package Rest;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class Day2 {
	
	@Test
	public void createBooking(){
		Response res =
		RestAssured
		.given()
		     .body("{\r\n"
				+ "    \"firstname\" : \"Jim\",\r\n"
				+ "    \"lastname\" : \"Brown\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}")
		     .header("Content-Type","application/json")
		     .header("Accept","application/json")
		.when()
		     .post("https://restful-booker.herokuapp.com/booking")
		.then()
		     .statusCode(200)
		     .log().all()
		     .extract().response();
		String fn =res.jsonPath().get("booking.firstname");
		String body=res.jsonPath().getString("booking.additionalneeds");
		int value =res.xmlPath().getInt("booking.totalprice");
		Assert.assertEquals(value, 111,"exactprice");
		Assert.assertEquals(fn, "Jim");
	}

}
