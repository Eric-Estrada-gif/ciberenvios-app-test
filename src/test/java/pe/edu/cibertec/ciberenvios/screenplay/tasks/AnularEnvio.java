package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final Boolean confirmar;

    public AnularEnvio(Boolean confirmar) {
        this.confirmar = confirmar;
    }

    public static AnularEnvio aceptandoElDialogo() {
        return instrumented(AnularEnvio.class, Boolean.TRUE);
    }

    public static AnularEnvio sinQueSePueda() {
        return instrumented(AnularEnvio.class, Boolean.FALSE);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetallePage.ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetallePage.ANULAR)
        );

        if (confirmar) {
            actor.attemptsTo(
                    WaitUntil.the(DetallePage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(DetallePage.ACEPTAR),
                    WaitUntil.the(DetallePage.conEstado("Anulado"), isVisible()).forNoMoreThan(10).seconds()
            );
        } else {
            actor.attemptsTo(
                    WaitUntil.the(DetallePage.ERROR, isVisible()).forNoMoreThan(10).seconds()
            );
        }
    }
}