package starter.ui.registration;

import net.serenitybdd.screenplay.targets.Target;

public class SummaryPage {

    public static Target LABEL_NAME = Target.the("Label name").locatedBy("//strong[contains(text(), 'Nombre')]/parent::p");
    public static Target LABEL_LAST_NAME = Target.the("Label last name").locatedBy("//strong[contains(text(), 'Apellido')]/parent::p");
    public static Target LABEL_AGE = Target.the("Label age").locatedBy("//strong[contains(text(), 'Edad')]/parent::p");
    public static Target LABEL_COUNTRY = Target.the("Label country").locatedBy("//strong[contains(text(), 'País')]/parent::p");
    public static Target LABEL_EMAIL = Target.the("Label email").locatedBy("//strong[contains(text(), 'Correo electrónico')]/parent::p");

}
