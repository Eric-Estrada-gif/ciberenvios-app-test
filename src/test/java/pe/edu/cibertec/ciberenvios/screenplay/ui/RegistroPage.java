package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {

    public static final Target DESTINO = Target.the("lista de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target PESO = Target.the("campo de peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target DESTINATARIO = Target.the("campo de destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo de DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo de celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target DIRECCION = Target.the("campo de dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CUPON = Target.the("campo de cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target CUPON_APLICADO = Target.the("cupón aplicado")
            .located(desplazar("lbl_cupon_aplicado"));

    public static final Target CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target APLICAR = Target.the("botón aplicar cupón")
            .located(desplazar("btn_aplicar"));

    public static final Target ACEPTAR = Target.the("botón aceptar")
            .located(AppiumBy.id("android:id/button1"));

    public static Target ciudad(String nombre) {
        return Target.the("ciudad " + nombre)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + nombre + "\")"
                ));
    }

    public static Target destinoElegido(String nombre) {
        return Target.the("destino elegido " + nombre)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/lbl_spinner_seleccion\").text(\"" + nombre + "\")"
                ));
    }

    public static Target servicio(String nombre) {
        String id = switch (nombre) {
            case "Estándar" -> "opc_estandar";
            case "Exprés" -> "opc_expres";
            default -> throw new IllegalArgumentException("Servicio no contemplado: " + nombre);
        };
        return Target.the("servicio " + nombre).located(desplazar(id));
    }

    public static Target entrega(String nombre) {
        String id = switch (nombre) {
            case "Recojo en agencia" -> "opc_agencia";
            case "Entrega a domicilio" -> "opc_domicilio";
            default -> throw new IllegalArgumentException("Entrega no contemplada: " + nombre);
        };
        return Target.the("entrega " + nombre).located(desplazar(id));
    }

    public static Target pago(String nombre) {
        String id = switch (nombre) {
            case "Yape" -> "opc_yape";
            case "Tarjeta" -> "opc_tarjeta";
            case "Efectivo en agencia" -> "opc_efectivo";
            default -> throw new IllegalArgumentException("Pago no contemplado: " + nombre);
        };
        return Target.the("pago " + nombre).located(desplazar(id));
    }

    private static By desplazar(String id) {
        return AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).setMaxSearchSwipes(8)"
                        + ".scrollIntoView(new UiSelector().resourceIdMatches(\".*:id/" + id + "\"))"
        );
    }
}