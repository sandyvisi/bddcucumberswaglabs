package pages;

import org.openqa.selenium.By;
import utils.TestPageHandler;

public class LoginPage extends TestPageHandler {
    private By usernamefld = By.id("user-name");
    private By passwordfld  = By.id("password");
    private By loginbtn = By.id("login-button");


    public void enterUserName(String username)
    {
        enterValue(usernamefld,username);
    }

    public void enterpassword(String password)
    {
        enterValue(passwordfld,password);
    }

    public void clickLogin()
    {
      click(loginbtn);
    }



}
