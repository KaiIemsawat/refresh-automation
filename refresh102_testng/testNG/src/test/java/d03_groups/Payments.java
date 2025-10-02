package d03_groups;

import org.testng.annotations.Test;

public class Payments {

    @Test(priority = 1, groups = {"regression"})
    void payWithAmex () {
        System.out.println("Pay with Amex");
    }

    @Test(priority = 2, groups = {"regression"})
    void payWithVisa () {
        System.out.println("Pay with Visa");
    }

    @Test(priority = 3, groups = {"regression"})
    void payWithMasterCard () {
        System.out.println("Pay with Master Card");
    }
}
