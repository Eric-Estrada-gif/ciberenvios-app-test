package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Escribir;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class BuscarEnvio implements Task {

    private final String codigo;

    public BuscarEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static BuscarEnvio conElCodigo(String codigo) {
        return instrumented(BuscarEnvio.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío {1} desde el inicio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.CODIGO, isVisible()).forNoMoreThan(15).seconds(),
                Escribir.elTexto(codigo, InicioPage.CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.RASTREAR),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
