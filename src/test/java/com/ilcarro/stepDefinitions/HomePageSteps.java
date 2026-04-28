package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static com.ilcarro.core.BasePage.driver;

public class HomePageSteps {
    HomePage home;

    @Given("User launches Chrome browser")
    public void launches_chrome_browser() {
        home = new HomePage(driver);
        home.launchBrowser();
    }

    @When("User opens ilcarro HomePage")
    public void user_opens_ilcarro_HomePage() {
        home.openUrl();

    }

    @Then("User verifies HomePage title is displayed")
    public void verifies_HomePage_title() {
        // home.isHomePageTitleDisplayed();

        new HomePage(driver).isHomePageTitleDisplayed();
    }

    @And("User closes browser")
    public void close_browser() {
        new HomePage(driver).closeBrowser();
    }

}
