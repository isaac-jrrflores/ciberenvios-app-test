package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SalirDeConstancia implements Task {

    public static SalirDeConstancia alInicio() {
        return instrumented(SalirDeConstancia.class);
    }

    @Override
    @Step("{0} sale de la constancia hacia la pantalla de Inicio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                DesplazarHasta.elementoConId("btn_ir_inicio"),
                WaitUntil.the(ConstanciaPage.BTN_IR_INICIO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConstanciaPage.BTN_IR_INICIO),
                WaitUntil.the(InicioPage.INP_CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
