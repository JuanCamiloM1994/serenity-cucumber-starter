package starter.stepdefinitions;

import io.cucumber.datatable.DataTable;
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

import java.util.List;

public class RegistrationStepDefinitions {

    String name = "";
    String lastName = "";
    String age = "";
    String email = "";
    String country = "";

    @Given("{actor} wants to sign up in the application")
    public void wantsToSignUpInTheApplication(Actor actor) {

        actor.attemptsTo(
                Open.browserOn(new RegisterPage()));
    }

    @When("{actor} sends the required information to sign up")
    public void sendsRequiredInformationToSignUp(Actor actor, DataTable userInfo) {

        List<List<String>> rows = userInfo.asLists(String.class);

        for(List<String> columns : rows) {
            name = columns.get(0);
            lastName = columns.get(1);
            age = columns.get(2);
            email = columns.get(3);
            country = columns.get(4);
        }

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
                new DoNotSentRequiredInformation(name, lastName)
        );
    }

    @Then("{actor} should be told all fields are required")
    public void shouldBeToldAllFieldsAreRequired(Actor actor) {
        actor.attemptsTo(
                new ShouldSeeAllFieldsAreRequired()
        );
    }

}
