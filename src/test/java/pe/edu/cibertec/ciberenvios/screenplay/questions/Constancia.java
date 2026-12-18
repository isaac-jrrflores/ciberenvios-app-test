package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;

public class Constancia {

    public static Question<Boolean> estaVisible() {
        return Visibility.of(ConstanciaPage.LBL_ENVIO_REGISTRADO)
                .describedAs("la confirmación de envío registrado");
    }

    public static Question<String> codigo() {
        return Text.of(ConstanciaPage.LBL_CODIGO).describedAs("el código de la constancia");
    }

    public static Question<String> monto() {
        return Question.about("el monto de la constancia")
                .answeredBy(actor -> Text.of(ConstanciaPage.LBL_MONTO)
                        .answeredBy(actor)
                        .replace('\u00a0', ' ')
                        .replaceAll("\\s+", " ")
                        .trim());
    }
}
