package com.zara.e2e.stepdefinitions.authentication;

import com.zara.e2e.interactions.WaitForMessage;
import com.zara.e2e.questions.TheCurrentPage;
import com.zara.e2e.questions.TheMessage;
import com.zara.e2e.tasks.Login;
import com.zara.e2e.tasks.Logout;
import com.zara.e2e.tasks.OpenPage;
import com.zara.e2e.userinterfaces.DashboardPage;
import com.zara.e2e.userinterfaces.LoginPage;
import com.zara.e2e.utils.Constants;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class AuthenticationStepDefinition {

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenPage.at(Constants.PATH_LOGIN)
        );
    }

    @When("I enter the credentials {string} and {string}")
    public void iEnterTheCredentials(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(email, password)
        );
    }

    @When("I log in as the administrator")
    public void iLogInAsTheAdministrator() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.asAdministrator()
        );
    }

    @When("I log in as the administrator with an invalid password")
    public void iLogInAsTheAdministratorWithAnInvalidPassword() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.asAdministratorWithInvalidPassword()
        );
    }

    @Then("I should see the dashboard")
    public void iShouldSeeTheDashboard() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(DashboardPage.TITLE),
                Ensure.that(TheCurrentPage.url()).contains("dashboard")
        );
    }

    @Then("I should see a login message containing {string}")
    public void iShouldSeeALoginMessageContaining(String fragment) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginPage.ERROR_MESSAGE, WebElementStateMatchers.isVisible()),
                Ensure.that(TheMessage.displayedOn(LoginPage.ERROR_MESSAGE)).containsIgnoringCase(fragment)
        );
    }

    @When("I log out")
    public void iLogOut() {
        OnStage.theActorInTheSpotlight().attemptsTo(Logout.now());
    }

    @Then("I should be back on the login page")
    public void iShouldBeBackOnTheLoginPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(TheCurrentPage.url()).contains("index.html")
        );
    }

    @And("I click on the registration link")
    public void iClickOnTheRegistrationLink() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(LoginPage.REGISTER_LINK)
        );
    }
}
