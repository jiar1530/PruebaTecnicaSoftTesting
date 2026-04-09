package co.com.certificacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target LINK_LOGIN = Target.the("Link Login").located(By.xpath( "//button[text()='Log in']"));
    //*[@id="countries_dropdown_menu"]
    public static final Target TXT_USERNAME = Target.the("First Name").located(By.xpath("//form[@id='login']/div/input"));
    //*[@id="registerForm"]/div[1]
    public static final Target TXT_PASSWORD = Target.the("Last Name*").located(By.xpath("//form[@id='login']/div[2]/input"));
    //*[@id="lastName"]
    public static final Target BTN_LOGIN = Target.the("Button Login").located(By.xpath("//button[@type='submit']"));
    public static final Target LBL_USERNAME = Target.the("Label Username").located(By.xpath("//div[@id='app']/div/header/div/div[2]/ul/div/button/span"));
    public static final Target LBL_PAGINA = Target.the("Label Pagina").located(By.xpath("//*[@id='app']/div/header/div/div[2]/ul/div/button/span[1]"));

}
