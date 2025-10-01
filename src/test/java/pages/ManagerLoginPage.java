package pages;

import com.github.javafaker.Faker;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.Driver;

import java.time.Duration;

public class ManagerLoginPage {
    private By ManegerLoginButton= By.xpath("//button[@class=\"btn btn-primary btn-lg\" and contains(.,\"Bank\")]");
    private By AddCustomerButton = By.xpath(  "//button[@ng-class=\"btnClass1\"]");


    public  CustomerManagementPage  LoginManeger() {
        Driver.getDriver().findElement(ManegerLoginButton).click();
        Assert.assertTrue(Driver.getDriver().findElement(AddCustomerButton).isDisplayed());


        return  new CustomerManagementPage();
    }





}








