package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    // Paso 1: Paquete
    public static final Target LBL_PASO = Target.the("indicador de paso")
            .located(AppiumBy.id("lbl_paso"));

    public static final Target SPN_DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static Target opcionDestino(String ciudad) {
        return Target.the("opción de destino " + ciudad)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion\").text(\"" + ciudad + "\")"
                ));
    }

    public static final Target INP_PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPC_ESTANDAR = Target.the("opción servicio estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target OPC_EXPRES = Target.the("opción servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target BTN_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));

    // Paso 2: Destinatario
    public static final Target INP_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target INP_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target INP_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target OPC_AGENCIA = Target.the("opción recojo en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target OPC_DOMICILIO = Target.the("opción entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target INP_DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    // Paso 3: Pago
    public static final Target LBL_RESUMEN_TOTAL = Target.the("total del resumen")
            .located(AppiumBy.id("lbl_resumen_total"));

    public static final Target INP_CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BTN_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target LBL_CUPON_APLICADO = Target.the("indicador de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    public static final Target OPC_YAPE = Target.the("opción de pago Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target OPC_TARJETA = Target.the("opción de pago Tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));

    public static final Target OPC_EFECTIVO = Target.the("opción de pago Efectivo")
            .located(AppiumBy.id("opc_efectivo"));

    public static final Target BTN_PAGAR = Target.the("botón Pagar")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().textMatches(\"(?i)^pagar.*\")"
            ));
}
