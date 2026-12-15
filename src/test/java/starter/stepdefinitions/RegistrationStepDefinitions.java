package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;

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
                Open.url("http://127.0.0.1:5501/register.html"));
    }

    @When("{actor} sends the required information to sign up")
    public void sendsRequiredInformationToSignUp(Actor actor) throws URISyntaxException {
        actor.attemptsTo(
                Enter.theValue(name).into("//input[@id='name']"),
                Enter.theValue(lastName).into("//input[@id='last-name']"),
                Enter.theValue(age).into("//input[@id='age']"),
                SelectFromOptions.byVisibleText(country).from("//select[@id='country']"),
                Click.on("//input[@id='sex-m']"),
                Enter.theValue(email).into("//input[@id='email']"),
                Click.on("//input[@id='monday']"),
                Upload.theClasspathResource("pictures/images.jpg")
                        .to(Target.the("picture field")
                                .locatedBy("//input[@id='picture']")),
                Click.on("//button[@id='save-btn']")
        );
    }

    @Then("{actor} should have a new account created")
    public void shouldHaveANewAccountCreated(Actor actor) {
        actor.attemptsTo(
                Switch.toWindowTitled("Summary"),
                Ensure.that(Target.the("Name element")
                                .locatedBy("//strong[contains(text(), 'Nombre')]/parent::p")).text()
                        .containsIgnoringCase(name),
                Ensure.that(Target.the("lastName element")
                                .locatedBy("//strong[contains(text(), 'Apellido')]/parent::p")).text()
                        .containsIgnoringCase(lastName),
                Ensure.that(Target.the("age element")
                                .locatedBy("//strong[contains(text(), 'Edad')]/parent::p")).text()
                        .containsIgnoringCase(age),
                Ensure.that(Target.the("country element")
                                .locatedBy("//strong[contains(text(), 'País')]/parent::p")).text()
                        .containsIgnoringCase(country),
                Ensure.that(Target.the("email element")
                                .locatedBy("//strong[contains(text(), 'Correo electrónico')]/parent::p")).text()
                        .containsIgnoringCase(email)
        );
    }

    @When("{actor} does not send the required information")
    public void doesNotSendTheRequiredInformation(Actor actor) {
        actor.attemptsTo(
                Enter.theValue(name).into("//input[@id='name']"),
                Enter.theValue(lastName).into("//input[@id='last-name']"),
                Click.on("//button[@id='save-btn']")
        );
    }

    @Then("{actor} should be told all fields are required")
    public void shouldBeToldAllFieldsAreRequired(Actor actor) {
        actor.attemptsTo(
            Ensure.that(Target.the("Required field alert")
                    .locatedBy("//div[@role='alert']")).text()
                    .contains("Por favor diligencie todos los campos")
        );
    }

}
