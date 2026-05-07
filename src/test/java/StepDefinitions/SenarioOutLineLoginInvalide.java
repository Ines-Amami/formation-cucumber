package StepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SenarioOutLineLoginInvalide {
    WebDriver driver;
    @Given("je suis sur le site suit automation test")
    public void je_suis_sur_le_site_suit_automation_test() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");
    }

    @When("je clique sur le bouton pour regist")
    public void jeCliqueSurLeBoutonPourRegist() {
        WebElement BtnLogin=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnLogin.click();
    }
    @And("je tape {string}")
    public void jeTape(String username) {
        WebElement Username=driver.findElement(By.id("loginFrm_loginname"));
        Username.sendKeys(username);
    }

    @And("je saisie  {string}")
    public void jeSaisie(String password) {
        WebElement Password= driver.findElement(By.id("loginFrm_password"));
        Password.sendKeys(password);
    }

    @And("jes cliques sur le bouton login")
    public void jesCliquesSurLeBoutonLogin() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();
    }

    @Then("Echecs de redirection vers la page home et afichage de message erreur")
    public void echecsDeRedirectionVersLaPageHomeEtAfichageDeMessageErreur() {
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
