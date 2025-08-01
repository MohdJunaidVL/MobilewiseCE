package com.vassarlabs.projectname.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys(username);
    }

    public void clickOnContinueButton() {
        driver.findElement(By.xpath("//span[text()='Continue']//parent::button")).click();
    }
    public void clickOnSihnInButton(){
        driver.findElement(By.xpath("//input[@type='submit']")).click();
    }
    public void enterPassword(String password){
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);

    }
    public void verifyTheLandingPage(){

    }


}
