package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Escribir;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final String destino;
    private final String peso;
    private final String servicio;
    private final String destinatario;
    private final String dni;
    private final String celular;
    private final String entrega;
    private final String direccion;
    private final String cupon;
    private final String pago;

    public RegistrarEnvio(String destino, String peso, String servicio, String destinatario,
                          String dni, String celular, String entrega, String direccion,
                          String cupon, String pago) {
        this.destino = destino;
        this.peso = peso;
        this.servicio = servicio;
        this.destinatario = destinatario;
        this.dni = dni;
        this.celular = celular;
        this.entrega = entrega;
        this.direccion = direccion;
        this.cupon = cupon;
        this.pago = pago;
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class,
                datos.get("destino"),
                datos.get("peso"),
                datos.get("servicio"),
                datos.get("destinatario"),
                datos.get("dni"),
                datos.get("celular"),
                datos.get("entrega"),
                datos.get("direccion"),
                datos.get("cupon"),
                datos.get("pago")
        );
    }

    @Override
    @Step("{0} registra un envío a {1}")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.ENVIAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(InicioPage.ENVIAR),
                WaitUntil.the(RegistroPage.DESTINO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistroPage.DESTINO),
                WaitUntil.the(RegistroPage.ciudad(destino), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.ciudad(destino)),
                WaitUntil.the(RegistroPage.destinoElegido(destino), isVisible()).forNoMoreThan(10).seconds(),
                Escribir.elTexto(peso, RegistroPage.PESO),
                Click.on(RegistroPage.servicio(servicio)),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.CONTINUAR),

                WaitUntil.the(RegistroPage.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Escribir.elTexto(destinatario, RegistroPage.DESTINATARIO),
                Escribir.elTexto(dni, RegistroPage.DNI),
                Escribir.elTexto(celular, RegistroPage.CELULAR),
                Click.on(RegistroPage.entrega(entrega))
        );

        if ("Entrega a domicilio".equals(entrega)) {
            actor.attemptsTo(
                    WaitUntil.the(RegistroPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Escribir.elTexto(direccion, RegistroPage.DIRECCION)
            );
        }

        actor.attemptsTo(
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.CONTINUAR),
                WaitUntil.the(RegistroPage.CUPON, isVisible()).forNoMoreThan(10).seconds(),
                Escribir.elTexto(cupon, RegistroPage.CUPON),
                Click.on(RegistroPage.APLICAR),
                WaitUntil.the(RegistroPage.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.pago(pago)),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.CONTINUAR),
                WaitUntil.the(RegistroPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.ACEPTAR)
        );
    }
}