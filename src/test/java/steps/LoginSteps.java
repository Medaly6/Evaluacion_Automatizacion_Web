package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.Assert.assertTrue;
import java.util.List;

public class LoginSteps {
    private WebDriver driver;

    @Given("estoy en la página de la tienda")
    public void estoy_en_la_página_de_la_tienda() {
        driver = new ChromeDriver();
        driver.get("https://qalab.bensg.com/store");
        driver.manage().window().maximize();
    }

    @When("doy click en la opción iniciar sesión")
    public void doy_click_en_la_opción_iniciar_sesión() {
        //driver.findElement(By.xpath("//html/body/main/header/nav/div/div/div[1]/div[2]/div[3]/div/a")).click();
        driver.findElement(By.cssSelector(".user-info a")).click();
    }

    @And("doy click en el link text cree una cuenta aquí")
    public void doy_click_en_el_link_text_cree_una_cuenta_aquí() {
        driver.findElement(By.cssSelector(".no-account a")).click();
    }

    @And("lleno los campos del formulario para el registro")
    public void lleno_los_campos_del_formulario_para_el_registro() {
        driver.findElement(By.xpath("//label[@class='radio-inline'][2]")).click(); // PARA SRA
        driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Medaly");
        driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Arias");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("arias.ing6_"+System.currentTimeMillis()+ "@gmail.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("@my23456789A!");
        driver.findElement(By.xpath("//input[@name='birthday']")).sendKeys("06/06/1997");
        driver.findElement(By.xpath("//input[@name='psgdpr']")).click();
        driver.findElement(By.xpath("//input[@name='customer_privacy']")).click();
    }

    @And("doy click en el botón guardar")
    public void doy_click_en_el_botón_guardar() {
        driver.findElement(By.xpath("//button[@data-link-action='save-customer']")).submit();
    }

    @Then("debería visualizar mi usuario logeado en la pantalla")
    public void debería_visualizar_mi_usuario_logeado_en_la_pantalla() {
        List<WebElement> enlacesUserInfo = driver.findElements(By.xpath("//div[@class='user-info']//a"));
        int cantElementos = enlacesUserInfo.size();
        assertTrue("Error: El usuario no parece estar logeado (no se encontraron los 2 enlaces)", cantElementos == 2);
        driver.quit();
    }
}