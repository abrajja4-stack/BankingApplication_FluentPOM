package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.Driver;

import java.time.Duration;

public class CustomerLoginPage extends AccountManagementPage {

   private By customerLoginButton = By.xpath("//button[@ng-click=\"customer()\"]");
   private By userSelec = By.id("userSelect");
   private By login =By.xpath("//button[@class=\"btn btn-default\"]");
   private By loginout =By.xpath("//button[@class=\"btn logout\"]");


   public CustomerLoginPage customerLoginButton(){
       Driver.getDriver().findElement(customerLoginButton).click();
       return this;
   }

   public CustomerLoginPage userSelec(){
       for (String fullName : TestData.fullNames) {
           Select selectCustomer = new Select(Driver.getDriver().findElement(userSelec));
           selectCustomer.selectByVisibleText(fullName);
           Driver.getDriver().findElement(login).click();
           Assert.assertTrue(Driver.getDriver().findElement(loginout).isDisplayed());
           Driver.getDriver().findElement(loginout).click();
       }

       return this;

   }

































    /**
//     * Navigate to Customer Login page
//     */
//    public void navigateToCustomerLogin() {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(customerLoginButton));
//        customerLoginButton.click();
//    }
//
//    /**
//     * Login as a customer by name
//     */
//    public void loginAsCustomer(String customerName) {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOf(customerSelect));
//
//        Select select = new Select(customerSelect);
//        select.selectByVisibleText(customerName);
//
//        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
//        loginButton.click();
//    }
//
//    /**
//     * Login as a customer by index (1-based)
//     */
//    public void loginAsCustomerByIndex(int index) {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOf(customerSelect));
//
//        Select select = new Select(customerSelect);
//        select.selectByIndex(index);
//
//        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
//        loginButton.click();
//    }
//
//    /**
//     * Click Deposit button
//     */
//    public void clickDeposit() {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(depositButton));
//        depositButton.click();
//    }
//
//    /**
//     * Click Withdraw button
//     */
//    public void clickWithdraw() {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(withdrawButton));
//        withdrawButton.click();
//    }
//
//    /**
//     * Logout from customer account
//     */
//    public void logout() {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
//        logoutButton.click();
//    }
//
//    /**
//     * Click Home button
//     */
//    public void clickHome() {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeClickable(homeButton));
//        homeButton.click();
//    }
//
//    /**
//     * Get welcome message text
//     */
//    public String getWelcomeMessage() {
//        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOf(welcomeMessage));
//        return welcomeMessage.getText();
//    }
//
//    /**
//     * Check if logged in successfully
//     */
//    public boolean isLoggedIn() {
//        try {
//            WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(5));
//            wait.until(ExpectedConditions.visibilityOf(logoutButton));
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
}