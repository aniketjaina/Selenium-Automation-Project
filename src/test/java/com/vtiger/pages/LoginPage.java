package com.vtiger.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.UIActions;

public class LoginPage extends UIActions {
    public WebDriver driver;
    public LoginPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath ="//input[@name='user_name']")
    WebElement tb_userid;
    @FindBy(name = "user_password")
    WebElement tb_password;
    @FindBy(name = "Login")
    WebElement btn_login;
    @FindBy(xpath = "//*[contains(text(),'You must specify a valid username and password.')]")
    WebElement txt_ErrorMsg;

    public void login(String uid , String pwd)
    {
      SetUserId(uid);
      SetPassword(pwd);
      ClickLogin();
    }
    public void SetUserId(String uid)
    {
        SetInput(tb_userid,uid);
    }
    public void SetPassword(String pwd)
    {
       SetInput(tb_password,pwd);
    }
    public void ClickLogin()
    {
        ClickElement(btn_login);

    }
    public void verifyLogin()
    {
        ElementExits( btn_login);

    }
    public void VerifyErrorMsg()
    {
        ElementExits( txt_ErrorMsg);
    }


}
