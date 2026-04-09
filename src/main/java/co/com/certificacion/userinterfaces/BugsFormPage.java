package co.com.certificacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BugsFormPage {
    public static final Target TXT_FIRST_NAME = Target.the("First Name input")
            .located(By.id("firstName"));
            
    public static final Target TXT_LAST_NAME = Target.the("Last Name input")
            .located(By.id("lastName"));
            
    public static final Target TXT_PHONE = Target.the("Phone input")
            .located(By.id("phone"));
            
    public static final Target DDL_COUNTRY = Target.the("Country dropdown")
            .located(By.id("countries_dropdown_menu"));
            
    public static final Target TXT_EMAIL = Target.the("Email input")
            .located(By.id("emailAddress"));
            
    public static final Target TXT_PASSWORD = Target.the("Password input")
            .located(By.id("password"));
            
    public static final Target CHK_TERMS = Target.the("Terms and Conditions checkbox")
            .located(By.id("exampleCheck1"));
            
    public static final Target BTN_REGISTER = Target.the("Register button")
            .located(By.id("registerBtn"));
}
