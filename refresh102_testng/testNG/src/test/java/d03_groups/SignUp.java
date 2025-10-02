package d03_groups;

import org.testng.annotations.Test;

public class SignUp {

    @Test(priority = 1, groups = {"function", "regression"})
    void signupByEmail() {
        System.out.println("Signup by email");
    }


    @Test(priority = 2, groups = {"function"})
    void signupByGoogle() {
        System.out.println("Signup by google");
    }


    @Test(priority = 3, groups = {"function", "sanity", "regression"})
    void signupByFacebook() {
        System.out.println("Signup by facebook");
    }
}
