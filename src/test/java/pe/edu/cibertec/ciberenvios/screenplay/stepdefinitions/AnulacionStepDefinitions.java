package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.BuscarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnulacionStepDefinitions {

    @When("registra un envío de prueba")
    public void registraUnEnvioDePrueba() {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.con(Map.of(
                        "destino", "Cusco",
                        "peso", "2.3",
                        "servicio", "Exprés",
                        "destinatario", "Pedro Salas",
                        "dni", "45678912",
                        "celular", "987654321",
                        "entrega", "Entrega a domicilio",
                        "direccion", "Av. El Sol 315",
                        "cupon", "ENVIO10",
                        "pago", "Yape"
                ))
        );
    }

    @When("rastrea el envío {string} desde el inicio")
    public void rastreaDesdeElInicio(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                BuscarEnvio.conElCodigo(codigo)
        );
    }

    @When("anula el envío aceptando el diálogo")
    public void anulaAceptando() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.aceptandoElDialogo()
        );
    }

    @When("intenta anular el envío")
    public void intentaAnular() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.sinQueSePueda()
        );
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void mensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ERROR, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.mensajeDeAnulacion()).isEqualTo(mensaje)
        );
    }
}