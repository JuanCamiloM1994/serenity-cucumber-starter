package starter.tasks.registration;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.ui.registration.SummaryPage;

public class CheckNewAccountCreated implements Task {

    private final String name;
    private final String lastName;
    private final String age;
    private final String email;
    private final String country;

    public CheckNewAccountCreated(String name, String lastName, String age, String email, String country) {
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.country = country;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Switch.toWindowTitled("Summary"),
                Ensure.that(SummaryPage.LABEL_NAME).text()
                        .containsIgnoringCase(name),
                Ensure.that(SummaryPage.LABEL_LAST_NAME).text()
                        .containsIgnoringCase(lastName),
                Ensure.that(SummaryPage.LABEL_AGE).text()
                        .containsIgnoringCase(age),
                Ensure.that(SummaryPage.LABEL_COUNTRY).text()
                        .containsIgnoringCase(country),
                Ensure.that(SummaryPage.LABEL_EMAIL).text()
                        .containsIgnoringCase(email)
        );
    }
}
