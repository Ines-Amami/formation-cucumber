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

import java.util.ArrayList;
import java.util.List;

public class AjoutePanier {
    WebDriver driver;
    @Given("je suis sur le site suites automation test")
    public void je_suis_sur_le_site_suites_automation_test() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");

    }
    @When("je cliques sur le bouton pour register")
    public void je_cliques_sur_le_bouton_pour_register() {
        WebElement BtnRegister=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnRegister.click();
    }

    @And("je saisies login name")
    public void jeSaisiesLoginName() {
        WebElement Loginname=driver.findElement(By.id("loginFrm_loginname"));
        Loginname.sendKeys("inesamami");
    }

    @And("je saisie le password")
    public void jeSaisieLePassword() {
        WebElement password=driver.findElement(By.id("loginFrm_password"));
        password.sendKeys("123ines");
    }

    @And("je cliques sur le bouton logins")
    public void jeCliquesSurLeBoutonLogins() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();
    }
    @And("je clique sur le bouton HOME")
    public void jeCliqueSurLeBoutonHOME() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[1]/a"));
        BoutonLogin.click();

    }
    @And("clique sur le bouton AddToCart")
    public void cliqueSurLeBoutonAddToCart() {
        WebElement BoutonADDCart=driver.findElement(By.className("productcart"));
        BoutonADDCart.click();
    }

    @And("je clique sur le bouton Cart")
    public void jeCliqueSurLeBoutonCart()  {
        WebElement BoutonCart=driver.findElement(By.xpath("//*[@id=\"main_menu_top\"]/li[3]/a"));
        BoutonCart.click();
    }


    @And("Je saisi la quantite")
    public void je_saisi_la_quantite() {
        WebElement BoutonQuantite=driver.findElement(By.id("cart_quantity50"));
        BoutonQuantite.sendKeys("2");


    }

    @Then("un produit est ajouté au panier")
    public void unProduitEstAjoutéAuPanier() {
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
//        WebElement BoutonQuantite=driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/section/a"));
//        BoutonQuantite.click();



