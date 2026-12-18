package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.SalirDeConstancia;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvioConLosSiguientesDatos(Map<String, String> datos) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(datos)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String montoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.LBL_ENVIO_REGISTRADO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Constancia.estaVisible()).isTrue(),
                Ensure.that(Constancia.monto()).contains(montoEsperado)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        String codigo = theActorInTheSpotlight().recall(RegistrarEnvio.CODIGO_ENVIO);
        theActorInTheSpotlight().attemptsTo(
                SalirDeConstancia.alInicio(),
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @When("rastrea el envío con código {string}")
    public void rastreaElEnvioConCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                DesplazarHasta.elementoConId("lbl_estado"),
                WaitUntil.the(DetalleEnvioPage.LBL_ESTADO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(DetalleEnvio.estado()).isEqualTo(estadoEsperado)
        );
    }

    @And("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        String codigoEsperado = theActorInTheSpotlight().recall(RegistrarEnvio.CODIGO_ENVIO);
        theActorInTheSpotlight().attemptsTo(
                DesplazarHasta.elementoConId("lbl_codigo"),
                WaitUntil.the(DetalleEnvioPage.LBL_CODIGO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(DetalleEnvio.codigo()).isEqualTo(codigoEsperado)
        );
    }

    @And("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                DesplazarHasta.elementoConId("bloque_mapa"),
                WaitUntil.the(DetalleEnvioPage.BLOQUE_MAPA, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(DetalleEnvio.mapaVisible()).isTrue()
        );
    }
}
