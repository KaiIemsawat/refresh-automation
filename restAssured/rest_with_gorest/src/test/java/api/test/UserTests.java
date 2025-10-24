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
        System.out.println("----- TEST 1 -----");
        response.then().log().all();
        userPayload.setId(response.jsonPath().getInt("id"));
        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Test(priority = 2, dependsOnMethods = "testCreateUser")
    public void testGetUser() {
        Response response = UserEndpoint.getUser(this.userPayload.getId());
        System.out.println("----- TEST 2 -----");
        response.then().log().all();
        Assert.assertEquals(response.jsonPath().getString("name"), userPayload.getName());
    }

    @Test(priority = 3, dependsOnMethods = {"testCreateUser", "testGetUser"})
    public void testUpdateUser() {
        System.out.println("----- TEST 3 -----");

        userPayload.setName(faker.name().name());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setGender("female");
        userPayload.setStatus("inactive");
        Response response = UserEndpoint.updateUser(this.userPayload.getId(), userPayload);
        response.then().log().all();

        Assert.assertEquals(response.jsonPath().getInt("id"), userPayload.getId());
    }

    
}
