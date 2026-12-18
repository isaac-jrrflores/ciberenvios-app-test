package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.confirmando());
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.intentando());
    }

    @Then("debería ver el mensaje de error al anular {string}")
    public void deberiaVerElMensajeDeErrorAlAnular(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetalleEnvioPage.ERR_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(DetalleEnvio.errorAnulacion()).isEqualTo(mensajeEsperado)
        );
    }
}
