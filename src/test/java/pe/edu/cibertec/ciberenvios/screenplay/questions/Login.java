package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> mensajeError() {
        return Text.of(LoginPage.MENSAJE_ERROR).describedAs("el mensaje de error de login");
    }

    public static Question<Boolean> estaEnPantalla() {
        return Visibility.of(LoginPage.BTN_INGRESAR).describedAs("el botón Ingresar del login");
    }
}
