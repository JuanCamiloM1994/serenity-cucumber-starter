package starter.ui.transaction;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TransactionPage {

    public static Target BUTTON_ADD = Target.the("button add transaction").locatedBy("//button[contains(., 'Añadir transacción')]");
    public static Target BUTTON_SAVE = Target.the("button save").locatedBy("//button[contains(., 'Guardar')]");
    public static Target INPUT_DATE = Target.the("input date").located(By.id("date"));
    public static Target INPUT_AMOUNT = Target.the("input amount").located(By.id("amount"));
    public static Target INPUT_DESCRIPTION = Target.the("input description").located(By.id("description"));
    public static Target TBODY_DESCRIPTION = Target.the("tbody description").locatedBy("//tbody[@id='transactions-list']");

    public static String TRANSACTION_TABLE_XPATH = "//tbody[@id='transactions-list']";
}
