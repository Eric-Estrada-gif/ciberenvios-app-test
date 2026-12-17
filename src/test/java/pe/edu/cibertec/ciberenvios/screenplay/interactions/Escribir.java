package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsElement;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Escribir implements Interaction {

    private final String texto;
    private final Target campo;

    public Escribir(String texto, Target campo) {
        this.texto = texto;
        this.campo = campo;
    }

    public static Escribir elTexto(String texto, Target campo) {
        return instrumented(Escribir.class, texto, campo);
    }

    @Override
    @Step("{0} escribe {1}")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        WebElement elemento = real(campo.resolveFor(actor));

        if (elemento instanceof RemoteWebElement remoto && remoto.getId() != null) {
            try {
                driver.executeScript("mobile: replaceElementValue", Map.of(
                        "elementId", remoto.getId(),
                        "text", texto
                ));
                return;
            } catch (WebDriverException ignorado) {
                elemento = remoto;
            }
        }

        elemento.clear();
        elemento.sendKeys(texto);
    }

    private WebElement real(WebElement elemento) {
        while (elemento instanceof WrapsElement envoltorio) {
            elemento = envoltorio.getWrappedElement();
        }
        return elemento;
    }
}