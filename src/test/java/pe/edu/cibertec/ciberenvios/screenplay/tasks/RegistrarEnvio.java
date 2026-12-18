package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoConfirmacion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import java.util.HashMap;
import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CODIGO_ENVIO = "CODIGO_ENVIO";
    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, new HashMap<>(datos));
    }

    @Override
    @Step("{0} registra un envío en los 3 pasos")
    public <T extends Actor> void performAs(T actor) {
        String destino = valor("destino");
        String peso = valor("peso");
        String servicio = valor("servicio").toLowerCase();
        String destinatario = valor("destinatario");
        String dni = valor("dni");
        String celular = valor("celular");
        String entrega = valor("entrega").toLowerCase();
        String direccion = valor("direccion");
        String cupon = valor("cupon");
        String pago = valor("pago").toLowerCase();

        // Entrar desde Inicio
        actor.attemptsTo(
                WaitUntil.the(InicioPage.BTN_ENVIAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(InicioPage.BTN_ENVIAR)
        );

        // Paso 1: Paquete
        String idServicio = servicio.contains("expr") ? "opc_expres" : "opc_estandar";
        Target opcServicio = servicio.contains("expr") ? RegistroPage.OPC_EXPRES : RegistroPage.OPC_ESTANDAR;

        actor.attemptsTo(
                WaitUntil.the(RegistroPage.LBL_PASO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistroPage.SPN_DESTINO),
                WaitUntil.the(RegistroPage.opcionDestino(destino), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.opcionDestino(destino)),
                WaitUntil.the(RegistroPage.INP_PESO, isVisible()).forNoMoreThan(10).seconds(),
                Clear.field(RegistroPage.INP_PESO),
                Enter.theValue(peso).into(RegistroPage.INP_PESO),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elementoConId(idServicio),
                Click.on(opcServicio),
                DesplazarHasta.elementoConId("btn_continuar"),
                WaitUntil.the(RegistroPage.BTN_CONTINUAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.BTN_CONTINUAR)
        );

        // Paso 2: Destinatario
        actor.attemptsTo(
                WaitUntil.the(RegistroPage.INP_DESTINATARIO, isVisible()).forNoMoreThan(15).seconds(),
                Clear.field(RegistroPage.INP_DESTINATARIO),
                Enter.theValue(destinatario).into(RegistroPage.INP_DESTINATARIO),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elementoConId("inp_dni"),
                Clear.field(RegistroPage.INP_DNI),
                Enter.theValue(dni).into(RegistroPage.INP_DNI),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elementoConId("inp_celular"),
                Clear.field(RegistroPage.INP_CELULAR),
                Enter.theValue(celular).into(RegistroPage.INP_CELULAR),
                OcultarTeclado.siEstaVisible()
        );

        if (entrega.contains("domicilio")) {
            actor.attemptsTo(
                    DesplazarHasta.elementoConId("opc_domicilio"),
                    Click.on(RegistroPage.OPC_DOMICILIO),
                    DesplazarHasta.elementoConId("inp_direccion"),
                    WaitUntil.the(RegistroPage.INP_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Clear.field(RegistroPage.INP_DIRECCION),
                    Enter.theValue(direccion).into(RegistroPage.INP_DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        } else {
            actor.attemptsTo(
                    DesplazarHasta.elementoConId("opc_agencia"),
                    Click.on(RegistroPage.OPC_AGENCIA)
            );
        }

        actor.attemptsTo(
                DesplazarHasta.elementoConId("btn_continuar"),
                WaitUntil.the(RegistroPage.BTN_CONTINUAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.BTN_CONTINUAR)
        );

        // Paso 3: Pago
        actor.attemptsTo(
                WaitUntil.the(RegistroPage.LBL_RESUMEN_TOTAL, isVisible()).forNoMoreThan(15).seconds()
        );

        if (!cupon.isBlank()) {
            actor.attemptsTo(
                    DesplazarHasta.elementoConId("inp_cupon"),
                    Clear.field(RegistroPage.INP_CUPON),
                    Enter.theValue(cupon).into(RegistroPage.INP_CUPON),
                    OcultarTeclado.siEstaVisible(),
                    DesplazarHasta.elementoConId("btn_aplicar"),
                    Click.on(RegistroPage.BTN_APLICAR),
                    WaitUntil.the(RegistroPage.LBL_CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }

        String idPago;
        Target opcPago;
        if (pago.contains("yape")) {
            idPago = "opc_yape";
            opcPago = RegistroPage.OPC_YAPE;
        } else if (pago.contains("tarjeta")) {
            idPago = "opc_tarjeta";
            opcPago = RegistroPage.OPC_TARJETA;
        } else {
            idPago = "opc_efectivo";
            opcPago = RegistroPage.OPC_EFECTIVO;
        }

        actor.attemptsTo(
                DesplazarHasta.elementoConId(idPago),
                WaitUntil.the(opcPago, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(opcPago),
                DesplazarHasta.textoQueEmpieceCon("Pagar"),
                WaitUntil.the(RegistroPage.BTN_PAGAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.BTN_PAGAR),
                WaitUntil.the(DialogoConfirmacion.BTN_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DialogoConfirmacion.BTN_ACEPTAR),
                WaitUntil.the(ConstanciaPage.LBL_CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );

        String codigoGenerado = Text.of(ConstanciaPage.LBL_CODIGO).answeredBy(actor).trim();
        actor.remember(CODIGO_ENVIO, codigoGenerado);
    }

    private String valor(String clave) {
        String v = datos.get(clave);
        return v == null ? "" : v.trim();
    }
}
