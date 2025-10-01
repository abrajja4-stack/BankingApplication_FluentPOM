package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.Driver;

import java.time.Duration;

public class CustomerManagementPage extends ManagerLoginPage  {

    private String tempFirstName;//to stor firstname than but with last name

    private By AddCustomerButton = By.xpath("//button[@ng-class=\"btnClass1\"]");
    private By AddFirstName = By.xpath(  "//input[@placeholder=\"First Name\"]");
    private By AddLastName = By.xpath( "//input[@placeholder=\"Last Name\"]");
    private By AddPostCode = By.xpath( "//input[@placeholder=\"Post Code\"]");
    private By AddButton = By.xpath( "//button[@type=\"submit\"]");
    private By Cusstomer = By.xpath( "//button[@ng-class=\"btnClass3\"]");
    private By SerchCusstomer = By.xpath( "//input[@ng-model=\"searchCustomer\"]");
    private By DeletCusstomer = By.xpath( "//input[@ng-model=\"searchCustomer\"]");


    WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

    public CustomerManagementPage AddCustomerButton(){
        wait.until(ExpectedConditions.elementToBeClickable(AddCustomerButton));
        Driver.getDriver().findElement(AddCustomerButton).click();
        return this;
    }

    public CustomerManagementPage AddFirstName(String fname){
        wait.until(ExpectedConditions.visibilityOf(Driver.getDriver().findElement(AddFirstName)));
         Driver.getDriver().findElement( AddFirstName).sendKeys(fname);
        this.tempFirstName = fname;
        return this;
    }

    public CustomerManagementPage AddLastName(String lname){
        Driver.getDriver().findElement( AddLastName).sendKeys(lname);
        TestData.fullNames.add(tempFirstName + " " + lname);
        return this;
    }


    public CustomerManagementPage AddPostCode(String postCode){
        Driver.getDriver().findElement(AddPostCode).sendKeys(postCode);
        return this;
    }

//clic on add button and accept alart
    public AccountManagementPage AddButton(){
        Driver.getDriver().findElement( AddButton).click();
        try {//alart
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
        return new AccountManagementPage();

    }

    //method delet all customr
    public CustomerManagementPage DeletAllCustomer(){
        Driver.getDriver().findElement(Cusstomer).click();
        for (String fullName : TestData.fullNames) {
            WebElement searchField = Driver.getDriver().findElement(SerchCusstomer);
            searchField.clear();
            searchField.sendKeys(fullName);
            Driver.getDriver().findElement(DeletCusstomer);
        }
        return this;
    }

}