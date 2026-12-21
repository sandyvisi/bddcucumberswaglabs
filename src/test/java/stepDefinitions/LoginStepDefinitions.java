package stepDefinitions;

 import io.cucumber.java.en.*;
 import org.testng.Assert;
 import pages.LoginPage;

public class LoginStepDefinitions extends LoginPage {



    @When("user enters valid username and password {string} {string}")
    public void enterusernameandpassword(String string, String string2) {

        enterUserName("standard_user");
        enterpassword("secret_sauce");


    }
    @Then("user should be able to login")
    public void dashboard() {

        Assert.assertEquals(getTitleOfPage(),"Swag Labs");

    }

}
