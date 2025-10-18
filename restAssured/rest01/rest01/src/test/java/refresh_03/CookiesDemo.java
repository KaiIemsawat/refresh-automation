package refresh_03;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class CookiesDemo {

    String cookie_value;

    @Test(priority = 2)
    void testCookies() {
        given()
                .when()
                .get("https://google.com/")
                .then()
                .cookie("AEC", cookie_value) // could fail due to different time of visiting
                .log().all();
    }

    @Test(priority = 1)
    void getCookiesInfo () {
        Response res = given()
                .when()
                .get("https://google.com/");

        // Get single cookie from cookie name
        cookie_value = res.getCookie("AEC");
        System.out.println("Value of AEC cookie : " + cookie_value);

        Map<String, String> cookies = res.getCookies();

        for(Map.Entry<String, String> cookie : cookies.entrySet()) {
            System.out.println("Cookie : " + cookie.getKey() + ", Value : " + cookie.getValue());
        }
    }
}
