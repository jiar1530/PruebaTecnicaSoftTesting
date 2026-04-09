package co.com.certificacion.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static co.com.certificacion.userinterfaces.BugsFormPage.*;

public class FillBugsForm implements Task {

    private final String firstName;
    private final String lastName;
    private final String phone;
    private final String country;
    private final String email;
    private final String password;

    public FillBugsForm(String firstName, String lastName, String phone, String country, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.country = country;
        this.email = email;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstName).into(TXT_FIRST_NAME),
                Enter.theValue(lastName).into(TXT_LAST_NAME),
                Enter.theValue(phone).into(TXT_PHONE),
                SelectFromOptions.byVisibleText(country).from(DDL_COUNTRY),
                Enter.theValue(email).into(TXT_EMAIL),
                Enter.theValue(password).into(TXT_PASSWORD),
                new net.serenitybdd.screenplay.Interaction() {
                    @Override
                    public <T extends Actor> void performAs(T actor) {
                        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) net.serenitybdd.screenplay.abilities.BrowseTheWeb.as(actor).getDriver();
                        // Remover el atributo disabled (que es el bug de la página) y darle click
                        js.executeScript("document.getElementById('exampleCheck1').removeAttribute('disabled');");
                        js.executeScript("document.getElementById('exampleCheck1').click();");
                    }
                },
                Click.on(BTN_REGISTER)
        );
        
        try {
            // Pausa de 10 segundos para que el usuario pueda ver el formulario diligenciado
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }

    public static FillBugsForm withData(String firstName, String lastName, String phone, String country, String email, String password) {
        return Tasks.instrumented(FillBugsForm.class, firstName, lastName, phone, country, email, password);
    }
}

