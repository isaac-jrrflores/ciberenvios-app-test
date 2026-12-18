package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("título del login")
            .located(AppiumBy.id("lbl_titulo_login"));

    public static final Target INP_USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id("inp_usuario"));

    public static final Target INP_CLAVE = Target.the("campo contraseña")
            .located(AppiumBy.id("inp_clave"));

    public static final Target BTN_INGRESAR = Target.the("botón ingresar")
            .located(AppiumBy.id("btn_ingresar"));

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error de login")
            .located(AppiumBy.xpath(
                    "//*[(contains(@resource-id,':id/err_usuario') "
                            + "or contains(@resource-id,':id/err_clave') "
                            + "or contains(@resource-id,':id/err_login')) "
                            + "and string-length(@text) > 0]"
            ));
}
