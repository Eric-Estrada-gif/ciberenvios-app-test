package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Detalle {

    public static Question<String> estado() {

        return Text.of(DetallePage.ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigo() {

        return Text.of(DetallePage.CODIGO).describedAs("el código del detalle");
    }

    public static Question<Boolean> mapaVisible() {

        return actor -> DetallePage.MAPA.resolveFor(actor).isVisible();
    }

    public static Question<String> mensajeDeAnulacion() {
        return Text.of(DetallePage.ERROR).describedAs("el mensaje de anulación");
    }
}
