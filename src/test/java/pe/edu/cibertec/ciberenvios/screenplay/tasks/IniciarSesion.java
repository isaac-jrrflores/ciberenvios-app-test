package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion conCredenciales(String usuario, String clave) {
        return instrumented(IniciarSesion.class, usuario, clave);
    }

    @Override
    @Step("{0} inicia sesión con usuario '#usuario'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.INP_USUARIO, isVisible()).forNoMoreThan(15).seconds(),
                Clear.field(LoginPage.INP_USUARIO)
        );

        if (usuario != null && !usuario.isEmpty()) {
            actor.attemptsTo(Enter.theValue(usuario).into(LoginPage.INP_USUARIO));
        }

        actor.attemptsTo(Clear.field(LoginPage.INP_CLAVE));

        if (clave != null && !clave.isEmpty()) {
            actor.attemptsTo(Enter.theValue(clave).into(LoginPage.INP_CLAVE));
        }

        actor.attemptsTo(
                OcultarTeclado.siEstaVisible(),
                WaitUntil.the(LoginPage.BTN_INGRESAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_INGRESAR)
        );
    }
}
