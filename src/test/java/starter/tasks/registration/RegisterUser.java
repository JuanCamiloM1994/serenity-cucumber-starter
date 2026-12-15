package starter.tasks.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.actions.Upload;
import starter.ui.registration.RegisterForm;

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
                    Enter.theValue(name).into(RegisterForm.INPUT_NAME),
                    Enter.theValue(lastName).into(RegisterForm.INPUT_LAST_NAME),
                    Enter.theValue(age).into(RegisterForm.INPUT_AGE),
                    SelectFromOptions.byVisibleText(country).from(RegisterForm.INPUT_COUNTRY),
                    Click.on(RegisterForm.INPUT_SEX),
                    Enter.theValue(email).into(RegisterForm.INPUT_EMAIL),
                    Click.on(RegisterForm.INPUT_MONDAY),
                    Upload.theClasspathResource("pictures/images.jpg")
                            .to(RegisterForm.INPUT_PICTURE),
                    Click.on(RegisterForm.BUTTON_SAVE)
            );
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
