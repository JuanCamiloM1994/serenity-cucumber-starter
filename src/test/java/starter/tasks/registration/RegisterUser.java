package starter.tasks.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.targets.Target;

import java.net.URISyntaxException;

public class RegisterUser implements Task {

    private final String name;
    private final String lastName;
    private final String age;
    private final String email;
    private final String country;

    public RegisterUser(String name, String lastName, String age, String email, String country){

        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.country = country;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        try {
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
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
