package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
    WebDriver driver;

    @Given("je suis sur le suite automation test")
    public void je_suis_sur_le_suite_automation_test() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");
    }
    @When("je clique sur le bouton pour register")
    public void je_clique_sur_le_bouton_pour_register() {
        WebElement BtnRegister=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnRegister.click();
    }
    @And("je saisie login name")
    public void je_saisie_login_name() {
        WebElement Loginname=driver.findElement(By.id("loginFrm_loginname"));
        Loginname.sendKeys("inesamami");

    }
    @And("je saisie la password")
    public void je_saisie_la_password() {
        WebElement password=driver.findElement(By.id("loginFrm_password"));
        password.sendKeys("123ines");

    }
    @And("je clique sur le bouton login")
    public void je_clique_sur_le_bouton_login() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();

    }
    @And("je clique sur le bouton logoff")
    public void je_clique_sur_le_bouton_logoff() {
        WebElement BoutonLogoff=driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[10]/a"));
        BoutonLogoff.click();

    }
    @Then("je redirig ver la page home")
    public void je_redirig_ver_la_page_home() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://automationteststore.com/index.php?rt=account/logout";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }
        WebElement PageHome=driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/section/a"));
        PageHome.click();

    }


    }
