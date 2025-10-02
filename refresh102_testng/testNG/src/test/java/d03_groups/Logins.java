package d03_groups;

import org.testng.annotations.Test;

public class Logins {

    @Test(priority = 1, groups = {"sanity"})
    void loginByEmail() {
        System.out.println("Login by email");
    }


    @Test(priority = 2, groups = {"sanity"})
    void loginByGoogle() {
        System.out.println("Login by google");
    }


    @Test(priority = 3, groups = {"sanity"})
    void loginByFacebook() {
        System.out.println("Login by facebook");
    }
}
