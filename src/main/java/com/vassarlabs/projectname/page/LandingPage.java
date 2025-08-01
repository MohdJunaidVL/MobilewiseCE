package com.vassarlabs.projectname.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
    private WebDriver driver;

    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isWelcomeMessageDisplayed(String expectedWelcomeMessage) {
        String path = "//div[@class='p-card-header ng-star-inserted']/div/div/h2";
        String message1 = driver.findElement(By.xpath(path)).getText();
        String meassage2 = driver.findElement(By.xpath(path + "/following-sibling::p")).getText();
        String actualMessage = message1 + ", " + meassage2;
        System.out.println(actualMessage);
        return actualMessage.equals(expectedWelcomeMessage);
    }

    public boolean isAdministrationVisisble() {
        By administrativePath = By.xpath("//h2[text()='Administration']");
        System.out.println( driver.findElement(administrativePath).getText());
        return driver.findElement(administrativePath).isDisplayed();
    }

    public boolean isAApplicationVisisble() {
        By applicationPath = By.xpath("//h2[text()='Applications']");
        System.out.println( driver.findElement(applicationPath).getText());
        return driver.findElement(applicationPath).isDisplayed();
    }


}
