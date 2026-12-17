package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("título del login")
            .located(AppiumBy.id("lbl_titulo_login"));

    public static final Target USUARIO = Target.the("campo de usuario")
            .located(AppiumBy.id("inp_usuario"));

    public static final Target CLAVE = Target.the("campo de contraseña")
            .located(AppiumBy.id("inp_clave"));

    public static final Target INGRESAR = Target.the("botón ingresar")
            .located(AppiumBy.id("btn_ingresar"));

    public static final Target ERROR_USUARIO = Target.the("error de usuario")
            .located(AppiumBy.id("err_usuario"));

    public static final Target ERROR_CLAVE = Target.the("error de contraseña")
            .located(AppiumBy.id("err_clave"));

    public static final Target ERROR_LOGIN = Target.the("error de credenciales")
            .located(AppiumBy.id("err_login"));

    public static Target mensajeDe(String mensaje) {
        return switch (mensaje) {
            case "El usuario es obligatorio" -> ERROR_USUARIO;
            case "La contraseña es obligatoria" -> ERROR_CLAVE;
            case "Credenciales inválidas" -> ERROR_LOGIN;
            default -> throw new IllegalArgumentException("Mensaje no contemplado: " + mensaje);
        };
    }
}
