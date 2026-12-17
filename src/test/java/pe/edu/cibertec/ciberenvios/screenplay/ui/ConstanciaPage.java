package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConstanciaPage {

    public static final Target MONTO = Target.the("monto de la constancia")
            .located(AppiumBy.id("lbl_monto"));

    public static final Target CODIGO = Target.the("código de la constancia")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target IR_INICIO = Target.the("botón ir a inicio")
            .located(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).setMaxSearchSwipes(8)"
                            + ".scrollIntoView(new UiSelector().resourceIdMatches(\".*:id/btn_ir_inicio\"))"
            ));
}
