package refresh_03;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class HeadersDemo {

    @Test
    void testCookies() {
        given()
                .when()
                .get("https://google.com/")
                .then()
                .header("Content-Type", "text/html; charset=ISO-8859-1")
                .header("Content-Encoding", "gzip")
                .header("Server", "gws");
    }

    @Test
    void getHeaders() {
        Response res = given()
                .when()
                .get("https://google.com/");
        // Get specific header
        String headerValue = res.getHeader("Content-Type");
        System.out.println("Content-Type value ::::: " + headerValue);

        System.out.println("___________");

        // Get all headers
        Headers headers = res.getHeaders();
        for (Header header : headers) {
            System.out.println(header.getName() + " :: " + header.getValue());
        }
    }
}
