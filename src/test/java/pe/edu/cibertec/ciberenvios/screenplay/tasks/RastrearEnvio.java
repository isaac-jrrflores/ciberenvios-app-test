package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvio conCodigo(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío #codigo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.INP_CODIGO, isVisible()).forNoMoreThan(15).seconds(),
                Clear.field(InicioPage.INP_CODIGO),
                Enter.theValue(codigo).into(InicioPage.INP_CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.BTN_RASTREAR),
                WaitUntil.the(DetalleEnvioPage.LBL_ESTADO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
