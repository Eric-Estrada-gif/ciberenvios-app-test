package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.Escribir;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    public static final String CODIGO_RECIBIDO = "codigo";

    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvio conElCodigo(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío {1}")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ConstanciaPage.IR_INICIO),
                WaitUntil.the(InicioPage.CODIGO, isVisible()).forNoMoreThan(15).seconds(),
                Escribir.elTexto(codigo, InicioPage.CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.RASTREAR),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}