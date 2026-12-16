package starter.tasks.addTransaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.questions.GetTransactionInfo;

public class ShouldSeeTheTransaction implements Task {
    private final String amount;
    private final String description;

    public ShouldSeeTheTransaction(String amount, String description) {
        this.amount = amount;
        this.description = description;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Ensure.that(GetTransactionInfo.getDescription()).contains(amount),
                Ensure.that(GetTransactionInfo.getDescription()).contains(description)
        );
    }
}
