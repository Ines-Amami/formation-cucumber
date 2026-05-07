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

public class LogOut {
    WebDriver driver;
    @Given("je suis sur les suites automation test")
    public void je_suis_sur_les_suites_automation_test() {
            driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://automationteststore.com/");
    }

    @When("jes clique sur le boutons pour registers")
    public void jesCliqueSurLeBoutonsPourRegisters() {
        WebElement BtnRegister=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnRegister.click();
    }

    @And("jes saisie login name")
    public void jesSaisieLoginName() {
        WebElement Loginname=driver.findElement(By.id("loginFrm_loginname"));
        Loginname.sendKeys("inesamami");
    }

    @And("jes saisie la password")
    public void jesSaisieLaPassword() {
        WebElement password=driver.findElement(By.id("loginFrm_password"));
        password.sendKeys("123ines");
    }

    @And("jes clique sur le bouton login")
    public void jesCliqueSurLeBoutonLogin() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();
    }

    @And("jes clique sur le bouton logoff")
    public void jesCliqueSurLeBoutonLogoff() {
        WebElement BoutonLogoff=driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div[2]/div[1]/div/ul/li[10]/a"));
        BoutonLogoff.click();
    }

    @Then("jes redirig ver la page home")
    public void jesRedirigVerLaPageHome() {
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
