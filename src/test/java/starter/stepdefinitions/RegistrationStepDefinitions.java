package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;
import starter.tasks.registration.CheckNewAccountCreated;
import starter.tasks.registration.DoNotSentRequiredInformation;
import starter.tasks.registration.RegisterUser;
import starter.tasks.registration.ShouldSeeAllFieldsAreRequired;
import starter.ui.registration.RegisterPage;

import java.net.URISyntaxException;


public class RegistrationStepDefinitions {

    String name = "Juan";
    String lastName = "Martinez";
    String age = "26";
    String email = "Juan@test.com";
    String country = "Colombia";

    @Given("{actor} wants to sign up in the application")
    public void wantsToSignUpInTheApplication(Actor actor) {

        actor.attemptsTo(
                Open.browserOn(new RegisterPage()));
    }

    @When("{actor} sends the required information to sign up")
    public void sendsRequiredInformationToSignUp(Actor actor) throws URISyntaxException {
        actor.attemptsTo(
                new RegisterUser(name, lastName, age, email, country)
        );
    }

    @Then("{actor} should have a new account created")
    public void shouldHaveANewAccountCreated(Actor actor) {
        actor.attemptsTo(
                new CheckNewAccountCreated(name, lastName, age, email, country)
        );
    }

    @When("{actor} does not send the required information")
    public void doesNotSendTheRequiredInformation(Actor actor) {
        actor.attemptsTo(
                new DoNotSentRequiredInformation(name,lastName)
        );
    }

    @Then("{actor} should be told all fields are required")
    public void shouldBeToldAllFieldsAreRequired(Actor actor) {
        actor.attemptsTo(
                new ShouldSeeAllFieldsAreRequired()
        );
    }

}
