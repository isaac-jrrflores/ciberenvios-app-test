package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

public class DetalleEnvio {

    public static Question<String> estado() {
        return Text.of(DetalleEnvioPage.LBL_ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigo() {
        return Text.of(DetalleEnvioPage.LBL_CODIGO).describedAs("el código del envío en el detalle");
    }

    public static Question<Boolean> mapaVisible() {
        return Visibility.of(DetalleEnvioPage.BLOQUE_MAPA).describedAs("el mapa de la ruta");
    }

    public static Question<String> errorAnulacion() {
        return Text.of(DetalleEnvioPage.ERR_ANULAR).describedAs("el mensaje de error al anular");
    }
}
