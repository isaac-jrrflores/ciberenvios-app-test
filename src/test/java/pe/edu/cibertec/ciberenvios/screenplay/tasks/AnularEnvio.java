package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoConfirmacion;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final Boolean confirmarDialogo;

    public AnularEnvio(Boolean confirmarDialogo) {
        this.confirmarDialogo = confirmarDialogo;
    }

    public static AnularEnvio confirmando() {
        return instrumented(AnularEnvio.class, Boolean.TRUE);
    }

    public static AnularEnvio intentando() {
        return instrumented(AnularEnvio.class, Boolean.FALSE);
    }

    @Override
    @Step("{0} presiona Anular envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                DesplazarHasta.elementoConId("btn_anular"),
                DesplazarHasta.unPocoHaciaAbajo(),
                WaitUntil.the(DetalleEnvioPage.BTN_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetalleEnvioPage.BTN_ANULAR)
        );

        if (Boolean.TRUE.equals(confirmarDialogo)) {
            actor.attemptsTo(
                    WaitUntil.the(DialogoConfirmacion.BTN_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(DialogoConfirmacion.BTN_ACEPTAR),
                    DesplazarHasta.elementoConId("lbl_estado"),
                    WaitUntil.the(DetalleEnvioPage.LBL_ESTADO, containsText("Anulado")).forNoMoreThan(15).seconds()
            );
        } else {
            if (errorNoVisible(actor)) {
                actor.attemptsTo(DesplazarHasta.unPocoHaciaAbajo());
            }
            if (errorNoVisible(actor)) {
                actor.attemptsTo(
                        DesplazarHasta.elementoConId("btn_anular"),
                        WaitUntil.the(DetalleEnvioPage.BTN_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                        Click.on(DetalleEnvioPage.BTN_ANULAR),
                        DesplazarHasta.unPocoHaciaAbajo()
                );
            }
            actor.attemptsTo(
                    WaitUntil.the(DetalleEnvioPage.ERR_ANULAR, isVisible()).forNoMoreThan(15).seconds()
            );
        }
    }

    private <T extends Actor> boolean errorNoVisible(T actor) {
        return DetalleEnvioPage.ERR_ANULAR.resolveAllFor(actor)
                .stream()
                .noneMatch(elemento -> elemento.isVisible());
    }
}
