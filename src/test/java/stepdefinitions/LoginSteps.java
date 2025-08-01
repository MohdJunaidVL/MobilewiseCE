package stepdefinitions;

import com.vassarlabs.projectname.driver.WebdriverInitializer;
import com.vassarlabs.projectname.page.LoginPage;
import io.cucumber.java.en.*;


public class LoginSteps {
    LoginPage loginPage = new LoginPage(WebdriverInitializer.getDriver());


    @Given("the login page is opened")
    public void theLoginPageIsOpened() {
    }

    @When("the user enters username as {string} and clicks continue")
    public void theUserEntersUsernameAsAndClicksContinue(String username) {
        loginPage.enterUsername(username);
        loginPage.clickOnContinueButton();
    }

    @And("the user enters password as {string} and clicks continue")
    public void theUserEntersPasswordAsAndClicksContinue(String password) {
        loginPage.enterPassword(password);
        loginPage.clickOnSihnInButton();
    }




}
