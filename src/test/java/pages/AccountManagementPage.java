package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;

public class AccountManagementPage  extends CustomerManagementPage{

    private By OpenAccount =By.xpath( "//button[@ng-class=\"btnClass2\"]");
    private By SelactName = By.id("userSelect");
    private By SelactCurrency = By.id("currency");
    private By ProcessButton =By.xpath("//button[@type='submit']");
    private By HomeButton = By.xpath( "//button[@class=\"btn home\"]");




    public AccountManagementPage openMultipleAccounts() {
        for (String fullName : TestData.fullNames) {
            Driver.getDriver().findElement(OpenAccount).click();
            Select selectCustomer = new Select(Driver.getDriver().findElement(SelactName));
            selectCustomer.selectByVisibleText(fullName);
            Select selectCurr = new Select(Driver.getDriver().findElement(SelactCurrency));
            selectCurr.selectByVisibleText("Dollar");
            Driver.getDriver().findElement(ProcessButton).click();
            try {
                WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                String alertText = alert.getText();
                System.out.println("alertText = " + alertText);
                alert.accept();
                Thread.sleep(1000);
            } catch (TimeoutException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    public CustomerLoginPage clickHomeButton() {
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(HomeButton));
        Driver.getDriver().findElement(HomeButton).click();
        return new CustomerLoginPage() ;
    }

    public TransactionPage clickHomeButton1() {
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(HomeButton));
        Driver.getDriver().findElement(HomeButton).click();
        return new TransactionPage() ;
    }
        }





