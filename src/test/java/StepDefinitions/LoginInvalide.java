package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginInvalide {
    WebDriver driver;
    @Given("je suis sur le site suite automation test")
    public void je_suis_sur_le_site_suite_automation_test() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");
    }
    @When("je clique sur le bouton pour registers")
    public void je_clique_sur_le_bouton_pour_registers() {
        WebElement BtnLogin=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnLogin.click();
    }
    @And("je saisies login name Invalide")
    public void je_saisies_login_name_Invalide() {
        WebElement Loginname=driver.findElement(By.id("loginFrm_loginname"));
        Loginname.sendKeys("inesamami");
    }
    @And("je saisie la password Invalide")
    public void je_saisie_la_password_Invalide() {
        WebElement Loginname=driver.findElement(By.id("loginFrm_password"));
        Loginname.sendKeys("ine1564i");
    }
    @And ("je cliques sur le bouton login")
    public void je_cliques_sur_le_bouton_login() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();

    }
    @Then("Echec de redirection vers la page home et afichage de message erreur")
    public void echec_de_redirection_vers_la_page_home_et_afichage_de_message_erreur() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://automationteststore.com/index.php?rt=account/login";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }

    }
}
