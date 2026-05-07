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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CheckOut {
    WebDriver driver;
    @Given("je suis sur le sites suites automation test")
    public void je_suis_sur_le_sites_suites_automation_test() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");
    }

    @When("je cliques sur le boutons pour register")
    public void jeCliquesSurLeBoutonsPourRegister() {
        WebElement BtnRegister=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnRegister.click();
    }

    @And("je saisies logins name")
    public void jeSaisiesLoginsName() {
        WebElement Loginname=driver.findElement(By.id("loginFrm_loginname"));
        Loginname.sendKeys("inesamami");
    }

    @And("je saisies le password")
    public void jeSaisiesLePassword() {
        WebElement password=driver.findElement(By.id("loginFrm_password"));
        password.sendKeys("123ines");
    }

    @And("je cliques sur le boutons logins")
    public void jeCliquesSurLeBoutonsLogins() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();
    }

    @And("je clique sur le bouton hOME")
    public void jeCliqueSurLeBoutonHOME() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[1]/a"));
        BoutonLogin.click();
    }

    @And("clique sur le bouton AddTocart")
    public void cliqueSurLeBoutonAddTocart() {
        WebElement BoutonADDCart=driver.findElement(By.className("productcart"));
        BoutonADDCart.click();
    }

    @And("je clique sur le bouton cart")
    public void jeCliqueSurLeBoutonCart() {
        WebElement BoutonCart=driver.findElement(By.xpath("//*[@id=\"main_menu_top\"]/li[3]/a"));
        BoutonCart.click();
    }

    @And("Je saisi la Quantite")
    public void jeSaisiLaQuantite() {
        WebElement BoutonQuantite=driver.findElement(By.id("cart_quantity50"));
        BoutonQuantite.sendKeys("2");
    }

    @And("je clique sur le bouton Checkout")
    public void jeCliqueSurLeBoutonCheckout() {
        WebElement BoutonCheckout=driver.findElement(By.id("cart_checkout1"));
        BoutonCheckout.click();
    }

    @And("je clique sur le bouton confirm")
    public void jeCliqueSurLeBoutonConfirm() {
        WebElement BoutonConfirm=driver.findElement(By.id("checkout_btn"));
        BoutonConfirm.click();
    }

    @Then("order processed")
    public void orderProcessed() {
        String pageContent = driver.findElement(By.tagName("html")).getText();
        List<String> motRecherche = new ArrayList<>();
        motRecherche.add("Your Order Has Been Processed!");
        for (String mot : motRecherche) {
            if (pageContent.contains(mot)) {
                System.out.println("le mot " + mot + "  existe sur la page");
            } else {
                System.out.println("le mot " + mot + "  n'existe sur la page");
            }
        }

    }


    }


