package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import static com.ilcarro.core.BasePage.driver;

public class LoginSteps {

    LoginPage login;

    @And("User clicks on Log in link")
    public void user_clicks_on_log_in_link() {
        new HomePage(driver).clickOnLoginLink();

    }

    @And("User enters correct data")
    public void user_enters_correct_data() {
        login = new LoginPage(driver);
        login.enterData("test222@gmail.com", "Test12345!");

    }

    @And("User clicks on Yalla button")
    public void user_clicks_on_yalla_button() {
        login.clickOnYalla();

    }

    @Then("User verifies success message is displayed")
    public void verifyMessage() {


    }

    @And("User enters correct email and wrong password")
    public void enter_wrong_password(DataTable table) {
        login = new LoginPage(driver);
        login.enterWrongPassword(table);
    }

    @Then("User verifies error message is displayed")
    public void verify_error_Login() {
        login.verifyMessage("Login failed");
    }

}


// bob@tester.com, Password1!

// test222@gmail.com, Test12345!
