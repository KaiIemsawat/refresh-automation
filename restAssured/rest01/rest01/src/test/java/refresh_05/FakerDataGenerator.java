package refresh_05;

import com.github.javafaker.Faker;
import org.testng.annotations.Test;

public class FakerDataGenerator {

    @Test
    void testGenerateDummyData() {
        Faker faker = new Faker();

        String fullname = faker.name().fullName();
        String firstname = faker.name().firstName();
        String lastname = faker.name().lastName();

        String username = faker.name().username();
        String email = faker.internet().safeEmailAddress();
        String password = faker.internet().password();

        String phoneNum = faker.phoneNumber().cellPhone();

        System.out.println(firstname);
        System.out.println(lastname);
        System.out.println(fullname);
        System.out.println(username);
        System.out.println(email);
        System.out.println(password);
        System.out.println(phoneNum);
    }
}
