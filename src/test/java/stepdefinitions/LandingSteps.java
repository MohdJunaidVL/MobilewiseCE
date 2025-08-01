package stepdefinitions;

import com.vassarlabs.projectname.driver.WebdriverInitializer;
import com.vassarlabs.projectname.page.LandingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class LandingSteps {

    LandingPage landingPage = new LandingPage(WebdriverInitializer.getDriver());

    @Then("the landing page should display the text {string}")
    public void theLandingPageShouldDisplayTheText(String expectedWelcomeMessage) {
//        Assert.assertEquals(expectedWelcomeMessage,landingPage.isWelcomeMessageDisplayed(expectedWelcomeMessage));
        Assert.assertTrue(landingPage.isWelcomeMessageDisplayed(expectedWelcomeMessage),"Welcome message is not displayed correctly" );
    }

    @And("the modules {string} and {string} should be visible")
    public void theModulesAndShouldBeVisible(String admin, String apps) {
        Assert.assertTrue(landingPage.isAdministrationVisisble(),"Administration module not visible");
        Assert.assertTrue(landingPage.isAApplicationVisisble(),"Administration module not visible");
    }
}
