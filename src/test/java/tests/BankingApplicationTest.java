package tests;

import com.github.javafaker.Faker;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ManagerLoginPage;
import pages.TestData;
import utilities.ConfigRead;
import utilities.Driver;

import java.util.ArrayList;
import java.util.List;
/*
Target: https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login
Test Scenario:
Open 5 new customer accounts
Deposit 100 USD to each account
Withdraw 100 USD from any one account
Delete all created accounts
Verify account operations
Page Objects Needed:
ManagerLoginPage (manager interface elements)
CustomerManagementPage (add/delete customer elements)
AccountManagementPage (account creation elements)
CustomerLoginPage (customer interface elements)
TransactionPage (deposit/withdraw elements)
Assertions:
Verify account creation success
Verify deposit transactions
Verify withdrawal transactions
Verify account balance updates
Verify account deletion
 */
public class BankingApplicationTest {

    @BeforeMethod
    public void setup() {
        Driver.getDriver().get(ConfigRead.getProperty("url"));
    }

    @Test
    public void BankingApplicationTest() {
        Faker faker = new Faker();
        ManagerLoginPage managerLoginPage = new ManagerLoginPage();
        managerLoginPage
                .LoginManeger()
                .AddCustomerButton()
                .AddFirstName(faker.name().firstName())
                .AddLastName(faker.name().lastName())
                .AddPostCode(faker.address().zipCode())
                .AddButton()
                .AddFirstName(faker.name().firstName())
                .AddLastName(faker.name().lastName())
                .AddPostCode(faker.address().zipCode())
                .AddButton()
                .AddFirstName(faker.name().firstName())
                .AddLastName(faker.name().lastName())
                .AddPostCode(faker.address().zipCode())
                .AddButton()
                .AddFirstName(faker.name().firstName())
                .AddLastName(faker.name().lastName())
                .AddPostCode(faker.address().zipCode())
                .AddButton()
                .AddFirstName(faker.name().firstName())
                .AddLastName(faker.name().lastName())
                .AddPostCode(faker.address().zipCode())
                .AddButton()
                .openMultipleAccounts()
                .clickHomeButton()
                .customerLoginButton()
                .userSelec()
                .clickHomeButton1()
                .customerLoginButton1()
                .UserSelecToDeposit()
                .Withdraw()
                .clickHomeButtonT()
                .LoginManeger()
                .DeletAllCustomer();


        System.out.println("FullName" + TestData.fullNames);

        }


    @AfterMethod
    public void tearDown() {
        Driver.closeDriver();
    }}