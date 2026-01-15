package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {

    WebDriver driver;

    
    @FindBy(linkText = "Login") WebElement LinkLogin;
    @ FindBy(linkText ="Register") WebElement LinkRegister;    
    @FindBy(xpath ="//input[@name='Search[Keyword]']") WebElement txtsearch;
    @FindBy(xpath ="//button[@Value='Search']") WebElement btnsearch;
    @ FindBy(linkText ="Advance") WebElement LinkAdvancesearch;
    @FindBy(xpath ="//Li[@text()='No Product Found']") WebElement NoProductFound;
    public LandingPage(WebDriver driver) {
        PageFactory.initElements( driver,this);
    }

    // Actions & Validations
    public boolean isEmailDisplayed() {
        return LinkLogin.isDisplayed();
    }

    public boolean isRegisterDisplayed() {
        return LinkRegister.isDisplayed();
    }

    public boolean isAdvanceSearchDisplayed() {
        return LinkAdvancesearch.isDisplayed();
    }

    public void isEmailClickable() {
        LinkLogin.click();
    }

    public void isRegisterClickable() {
        LinkLogin.click();
    }

    public void isAdvanceSearchClickable() {
        LinkAdvancesearch.click();
    }

    public void searchBox(String text) {
        txtsearch.sendKeys(text);
    }

    public String NoProduct() {
        
		return NoProductFound.getText();
    }
    public void clickSearch ()
    { btnsearch.click();
    }
}
