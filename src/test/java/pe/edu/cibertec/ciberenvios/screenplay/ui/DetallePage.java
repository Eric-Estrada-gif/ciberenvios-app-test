package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetallePage {

    public static final Target ESTADO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target CODIGO = Target.the("código del detalle")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MAPA = Target.the("mapa de la ruta")
            .located(AppiumBy.id("bloque_mapa"));

    public static final Target ANULAR = Target.the("botón anular")
            .located(AppiumBy.id("btn_anular"));

    public static final Target ERROR = Target.the("error al anular")
            .located(AppiumBy.id("err_anular"));

    public static final Target ACEPTAR = Target.the("botón aceptar")
            .located(AppiumBy.id("android:id/button1"));

    public static Target conEstado(String estado) {
        return Target.the("estado " + estado)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/lbl_estado\").text(\"" + estado + "\")"
                ));
    }
}