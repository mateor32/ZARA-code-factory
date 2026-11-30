package com.zara.e2e.stepdefinitions.registration;

import com.zara.e2e.models.TestData;
import com.zara.e2e.questions.TheMessage;
import com.zara.e2e.tasks.OpenPage;
import com.zara.e2e.tasks.RegisterUser;
import com.zara.e2e.userinterfaces.RegisterPage;
import com.zara.e2e.utils.ActorMemory;
import com.zara.e2e.utils.Constants;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class RegistrationStepDefinition {

    @Given("I am on the registration page")
    public void iAmOnTheRegistrationPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenPage.at(Constants.PATH_REGISTER)
        );
    }

    @When("I fill in the registration form with unique data")
    public void iFillInTheRegistrationFormWithUniqueData() {
        String name     = TestData.uniqueName("User");
        String email    = TestData.uniqueEmail();
        String password = TestData.uniquePassword();

        OnStage.theActorInTheSpotlight().remember(ActorMemory.NAME, name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.EMAIL, email);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.PASSWORD, password);

        OnStage.theActorInTheSpotlight().attemptsTo(
                RegisterUser.withData(name, email, password)
        );
    }

    @When("I fill in the registration form with {string}, {string} and {string}")
    public void iFillInTheRegistrationFormWith(String name, String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegisterUser.withData(name, email, password)
        );
    }

    @When("I fill in the registration form with mismatched passwords")
    public void iFillInTheRegistrationFormWithMismatchedPasswords() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegisterUser.withMismatchedPasswords(
                        TestData.uniqueName("User"),
                        TestData.uniqueEmail(),
                        "Password123!",
                        "Password456!"
                )
        );
    }

    @Then("I should see a registration message containing {string}")
    public void iShouldSeeARegistrationMessageContaining(String fragment) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RegisterPage.ERROR_MESSAGE, WebElementStateMatchers.isVisible()),
                Ensure.that(TheMessage.displayedOn(RegisterPage.ERROR_MESSAGE)).containsIgnoringCase(fragment)
        );
    }
}
