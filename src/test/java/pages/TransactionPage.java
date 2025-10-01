package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.Driver;

import java.time.Duration;

public class TransactionPage extends CustomerManagementPage {


    private By customerLoginButton = By.xpath("//button[@ng-click=\"customer()\"]");
    private By Deposit =By.xpath("//button[@ng-class=\"btnClass2\"]");
    private By Amountnum =By.xpath("//input[@type=\"number\"]");
    private By DepositButton =By.xpath("//button[@type=\"submit\"]");
    private By WithdrawButton =By.xpath("//button[@class=\"btn btn-default\"]");
    private By message =By.xpath("//span[@ng-show=\"message\"]");
    private By userSelec = By.id("userSelect");
    private By login =By.xpath("//button[@class=\"btn btn-default\"]");
    private By loginout =By.xpath("//button[@class=\"btn logout\"]");
    private By Withdraw =By.xpath("//button[@ng-click=\"withdrawl()\"]");
    private By HomeButton = By.xpath( "//button[@class=\"btn home\"]");


    public TransactionPage customerLoginButton1(){
        Driver.getDriver().findElement(customerLoginButton).click();
        return this;
    }


    public TransactionPage UserSelecToDeposit() {
        for (String fullName : TestData.fullNames) {
            // اختيار الاسم من القائمة
            Select selectCustomer = new Select(Driver.getDriver().findElement(userSelec));
            selectCustomer.selectByVisibleText(fullName);
            Driver.getDriver().findElement(login).click();
            Driver.getDriver().findElement(Deposit).click();
            Driver.getDriver().findElement(Amountnum).sendKeys("100");
            Driver.getDriver().findElement(DepositButton).click();
            Assert.assertTrue(Driver.getDriver().findElement(message).isDisplayed());
            Driver.getDriver().findElement(loginout).click();


        }
        return this;


    }

    public TransactionPage Withdraw(){
        String firstName = TestData.fullNames.getFirst();
        Select selectCustomer = new Select(Driver.getDriver().findElement(userSelec));
        selectCustomer.selectByVisibleText(firstName);
        Driver.getDriver().findElement(login).click();
        Driver.getDriver().findElement(Withdraw).click();
        Driver.getDriver().findElement(Amountnum).sendKeys("100");
        Driver.getDriver().findElement(WithdrawButton).click();
        Assert.assertTrue(Driver.getDriver().findElement(message).isDisplayed());
        Driver.getDriver().findElement(loginout).click();


return this;
    }



    public CustomerManagementPage clickHomeButtonT() {
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(HomeButton));
        Driver.getDriver().findElement(HomeButton).click();
        return new CustomerManagementPage();
    }







}


