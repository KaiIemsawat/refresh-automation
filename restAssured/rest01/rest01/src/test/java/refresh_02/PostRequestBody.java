package refresh_02;

import org.json.JSONObject;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostRequestBody {
    /*
     * DIFFERENT WAYS TO CREATE 'POST' REQUEST BODY
     * 1 - Post request body using Hashmap
     * 2 - Post request body creation using Org.JSON
     * 3 - Post request body creation using Pojo class
     * 4 - Post request using external json file data
     */

    /*
     * ----- BEFORE USING THIS CLASS -----
     * make sure run 'npm run json-demo' from 'jsonfiles' directory
     */

    String id;

//    @Test(priority = 1)
//    public void testPostUsingHashmap() {
//        // Using Hashmap
////        HashMap<String, Object> data = new HashMap<>();
////        data.put("name", "Biscuit");
////        data.put("location", "Groveton");
////        data.put("phone", "703-123-456");
////        String[] courseArr = {"C", "C++", ".Net"};
////        data.put("courses", courseArr);
//
//        // Using JSONObject
//        JSONObject data = new JSONObject();
//        data.put("name", "Biscuit");
//        data.put("location", "Groveton");
//        data.put("phone", "703-123-456");
//        String[] courseArr = {"C", "C++", ".Net"};
//        data.put("courses", courseArr);
//
//        id = given()
//                .contentType("application/json")
////                .body(data) // for Hashmap method
//                .body(data.toString()) // for JSONObject method
//                .when().post("http://localhost:3000/students")
//                .jsonPath().get("id");
//    }

    @Test(priority = 1)
    public void testPostUsingPojo() {

        // Using POJO
        Pojo_PostRequest data = new Pojo_PostRequest();
        data.setName("Biscuit");
        data.setLocation("Fairfax");
        data.setPhone("703-321-1234");
        String[] coursesArr = {"C", "C++"};
        data.setCourses(coursesArr);

        id = given()
                .contentType("application/json")
                .body(data) // for Hashmap and Pojo method
                .when().post("http://localhost:3000/students")
                .jsonPath().get("id");
    }

    @Test(priority = 2)
    public void getAllStudents() {
        given()
                .when().get("http://localhost:3000/students/")
                .then()
                .log().all();
    }

    @Test(priority = 3,dependsOnMethods = "testPostUsingPojo" )
    public void getCreatedStudent() {
        given()
                .when().get("http://localhost:3000/students/" + id)
                .then()
                .log().all();
    }

    @Test(priority = 4, dependsOnMethods = "testPostUsingPojo")
    void deleteTesting() {
        System.out.println(id);
        given()
                .when().delete("http://localhost:3000/students/" + id)
                .then()
                .statusCode(200);
    }

}
