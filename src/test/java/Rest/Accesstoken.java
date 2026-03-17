package Rest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Accesstoken {

	@Test
	public void getAccesstoken() {
		RestAssured
		String Object Response = given()
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().log().all()
		.post("https://rahulshettyacademy.com/oauthapi/getCourseDetails?access_token=yKJXEVrdxh1Wg3CPXGBg1w==")
		.asString();
	      
	}
}
