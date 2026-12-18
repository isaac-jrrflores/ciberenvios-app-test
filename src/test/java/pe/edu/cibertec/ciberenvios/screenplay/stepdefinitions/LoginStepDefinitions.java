package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Inicio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.LBL_BIENVENIDA, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesionConCredenciales(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.LBL_BIENVENIDA, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Inicio.saludo()).isEqualTo(saludoEsperado)
        );
    }

    @Then("debería ver el mensaje de error de login {string}")
    public void deberiaVerElMensajeDeErrorDeLogin(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginPage.MENSAJE_ERROR, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Login.mensajeError()).isEqualTo(mensajeEsperado)
        );
    }

    @And("debería seguir en la pantalla de login")
    public void deberiaSeguirEnLaPantallaDeLogin() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginPage.BTN_INGRESAR, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Login.estaEnPantalla()).isTrue(),
                Ensure.that(Login.titulo()).isEqualTo("Ingresa a tu cuenta")
        );
    }
}
