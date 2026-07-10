package com.vtiger.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    public WebDriver driver;
    public HomePage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(linkText = "Home")
    WebElement lnk_Home;
    @FindBy(linkText = "Logout")
    WebElement lnk_Logout;

    public void VerifyHome()
    {
        lnk_Home.isDisplayed();
    }
    public void VerifyLogout()
    {
        lnk_Logout.isDisplayed();
    }



}
