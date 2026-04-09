package co.com.certificacion.stepdefinitions;

import co.com.certificacion.question.ValidarInformacion;
import co.com.certificacion.tasks.Login;
import co.com.certificacion.tasks.Navigate;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static co.com.certificacion.userinterfaces.LoginPage.LBL_PAGINA;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import static org.hamcrest.core.IsEqual.equalTo;

public class LoginStepDefinitions {

    @Before
    public void prepareStage() {
        OnStage.setTheStage(new OnlineCast());

    }
    @Given("that a {string} enters the portal")
    public void goToThePortal(String actor) {

        theActorCalled(actor).wasAbleTo(Navigate.openUrl());
    }

    @When("I enter personal data into the Form {string} {string} {string} {string} {string} {string}")
    public void enterPersonalDataIntoForm(String firstName, String lastName, String phone, String country, String email, String password) {
        theActorInTheSpotlight().attemptsTo(co.com.certificacion.tasks.FillBugsForm.withData(firstName, lastName, phone, country, email, password));
    }


    @Then("Confirmo Ingreso a la Pagina")
    public void confirmoIngresoALaPagina() {
        // theActorInTheSpotlight().should(seeThat(ValidarInformacion.ValidarTexto(LBL_PAGINA),
        //         equalTo("HELLO, JOHN")
        // ));
    }
}