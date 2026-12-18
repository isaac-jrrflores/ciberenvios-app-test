package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.Dimension;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DesplazarHasta implements Interaction {

    private static final String PREFIJO_ID = "edu.pe.cibertec.ciberenvios:id/";
    private static final String ACCION_BAJAR = "SCROLL_DOWN";
    private final String expresionUiAutomator;
    private final String descripcion;

    public DesplazarHasta(String expresionUiAutomator, String descripcion) {
        this.expresionUiAutomator = expresionUiAutomator;
        this.descripcion = descripcion;
    }

    public static DesplazarHasta elementoConId(String id) {
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().resourceId(\"" + PREFIJO_ID + id + "\"))";
        return instrumented(DesplazarHasta.class, selector, "id " + id);
    }

    public static DesplazarHasta textoQueEmpieceCon(String prefijo) {
        String selector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().textMatches(\"(?i)^" + prefijo + ".*\"))";
        return instrumented(DesplazarHasta.class, selector, "texto '" + prefijo + "'");
    }

    public static DesplazarHasta unPocoHaciaAbajo() {
        return instrumented(DesplazarHasta.class, ACCION_BAJAR, "un poco hacia abajo");
    }

    @Override
    @Step("{0} se desplaza hasta #descripcion")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        if (ACCION_BAJAR.equals(expresionUiAutomator)) {
            try {
                Dimension tamano = driver.manage().window().getSize();
                driver.executeScript("mobile: scrollGesture", Map.of(
                        "left", (int) (tamano.width * 0.1),
                        "top", (int) (tamano.height * 0.25),
                        "width", (int) (tamano.width * 0.8),
                        "height", (int) (tamano.height * 0.55),
                        "direction", "down",
                        "percent", 0.85
                ));
            } catch (Exception ignored) {
                // Si la pantalla ya está al final o no es desplazable, el WaitUntil posterior validará el elemento.
            }
            return;
        }
        try {
            driver.findElement(AppiumBy.androidUIAutomator(expresionUiAutomator));
        } catch (Exception ignored) {
            // Si la pantalla no es desplazable o ya es visible, el WaitUntil posterior validará el elemento.
        }
    }
}
