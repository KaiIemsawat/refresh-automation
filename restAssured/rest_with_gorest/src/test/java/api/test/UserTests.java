package api.test;

import api.endpoints.UserEndpoint;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTests {

    Faker faker;
    User userPayload;

    @BeforeClass
    public void setupData() {
        faker = new Faker();
        userPayload = new User();

        userPayload.setName(faker.name().name());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setGender("male");
        userPayload.setStatus("active");
    }

    @Test(priority = 1)
    public void testCreateUser() {
        Response response = UserEndpoint.createUser(userPayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 201);
    }
}
