package starter.tasks.addTransaction;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import starter.ui.transaction.TransactionPage;

public class CreatTransaction {
    //Other alternative to create a task

    public static Performable withInfo(String date, String amount, String description){
        return Task.where("{0} adds a new transaction",
                Click.on(TransactionPage.BUTTON_ADD),
                Enter.theValue(date).into(TransactionPage.INPUT_DATE),
                Enter.theValue(amount).into(TransactionPage.INPUT_AMOUNT),
                Enter.theValue(description).into(TransactionPage.INPUT_DESCRIPTION),
                Click.on(TransactionPage.BUTTON_SAVE)
        );
    }
}
