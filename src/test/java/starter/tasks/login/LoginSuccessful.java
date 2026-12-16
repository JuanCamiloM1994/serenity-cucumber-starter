package starter.tasks.login;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.login.LoginForm;

public class LoginSuccessful implements Task {

    private final String username;
    private final String password;

    public LoginSuccessful(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(username).into(LoginForm.INPUT_USERNAME),
                Enter.theValue(password).into(LoginForm.INPUT_PASSWORD),
                Click.on(LoginForm.BUTTON_LOGIN)
        );
    }
}
