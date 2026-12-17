package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingreso(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registra(DataTable tabla) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.con(tabla.asMap())
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void constancia(String monto) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                WaitUntil.the(ConstanciaPage.MONTO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
        actor.remember(RastrearEnvio.CODIGO_RECIBIDO, Constancia.codigo().answeredBy(actor));
    }

    @When("rastrea el envío con el código recibido")
    public void rastrea() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RastrearEnvio.CODIGO_RECIBIDO);
        actor.attemptsTo(RastrearEnvio.conElCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void estado(String estado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void codigoDeLaConstancia() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RastrearEnvio.CODIGO_RECIBIDO);
        actor.attemptsTo(
                Ensure.that(Detalle.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void mapa() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.MAPA, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Detalle.mapaVisible()).isTrue()
        );
    }
}
