package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;

public class RegistrationStepDefinitions {

    @Given("{actor} wants to sign up in the application")
    public void wantsToSignUpInTheApplication(Actor actor){
        System.out.println("Hello world!");
    }
}
