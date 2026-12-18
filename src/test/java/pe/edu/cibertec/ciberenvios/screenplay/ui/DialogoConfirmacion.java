package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DialogoConfirmacion {

    public static final Target BTN_ACEPTAR = Target.the("botón Aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));

    public static final Target BTN_CANCELAR = Target.the("botón Cancelar del diálogo")
            .located(AppiumBy.id("android:id/button2"));
}
