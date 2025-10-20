package refresh_04;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ParsingJsonResponseData {

    /* call 'npm run json-bookstore-demo' from '/Doc/d/P/Y/Au/S/basic-automation/res/jsonfiles' before testing*/
    @Test
    void testJsonResponse1() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/store")
                .then()
                .statusCode(200)
                .header("Content-Type", "application/json")
                .body("book[3].title", equalTo("The Hobbit"));
    }

    @Test
    void testJsonResponse2() {
        Response res = given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/store");

        Assert.assertEquals(res.getStatusCode(), 200);
    }

    @Test
    void testJsonResponse3() {
        Response res = given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/store");

        Assert.assertEquals(res.header("Content-Type"), "application/json");
    }

    @Test
    void testJsonResponse4() {
        Response res = given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/store");

        String title = res.jsonPath().get("book[3].title").toString(); // By default, it will return as Object
        Assert.assertEquals(title, "The Hobbit");
    }

    @Test
    void testJsonResponse5() {
        Response res = given()
                .contentType(ContentType.JSON)
                .when()
                .get("http://localhost:3000/store");

        JSONObject jsonObject = new JSONObject(res.asString()); // asString() not toString()
        double totalPrice = 0.0;
        for (int i = 0; i < jsonObject.getJSONArray("book").length(); i++) {
            // Get Sting value then convert to double
            double bookPrice = Double.parseDouble(jsonObject.getJSONArray("book").getJSONObject(i).get("price").toString());
            totalPrice += bookPrice;
        }
        Assert.assertEquals(totalPrice, 369.98);
    }

    @Test
    void testCountNumberOfBook() {
        Response res = given()
                .when()
                .get("http://localhost:3000/store")
                .then()
                .statusCode(200)
                // .extract().response(); <-- to get information from response
                .extract()
                .response();

        int bookCount = res.jsonPath().getList("book").size();

        System.out.println("Total book count : " + bookCount);

        Assert.assertEquals(bookCount, 20);
    }
}
