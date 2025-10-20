package refresh_06_ApiChaining;

import com.github.javafaker.Faker;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;



public class CreateUser {
    @Test
    void createUser(ITestContext context) { // 'ITestContext context' will save context from this text
        Faker faker = new Faker();

        JSONObject data = new JSONObject();

        data.put("name", faker.name().fullName());
        data.put("gender", "male");
        data.put("email", faker.internet().emailAddress());
        data.put("status", "inactive");

        String bearerToken = "aff403522dfbafab43b9a57cf384f97a00ea93453f4870bbae73a75b5afacc71"; // from https://gorest.co.in/my-account/access-tokens

        int id = given()
                .header("Authorization", "Bearer " + bearerToken)
                .contentType("application/json")
                .body(data.toString())
                .when()
                .post("https://gorest.co.in/public/v2/users")
                .jsonPath()
                .getInt("id");

        System.out.println("Generated ID :: " + id);

        // Below, the attribute will only be able to use in 'test' level. Not 'suit' level
//        context.setAttribute("user_id", id); // Saving context with declared attribute

        // Below, the attribute will be able to be used across suit
        context.getSuite().setAttribute("user_id", id);
    }
}
