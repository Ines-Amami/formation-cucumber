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

public class LoginDataDriven {
    WebDriver driver;
    @Given("je sui sur le suite automation test")
    public void je_sui_sur_le_suite_automation_test() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");
    }

    @When("je clique sur le bouton pour registe")
    public void jeCliqueSurLeBoutonPourRegiste() {
        WebElement BtnRegister=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnRegister.click();
    }

    @And("je saisie login {string}")
    public void jeSaisieLogin(String username) {
        WebElement Loginname=driver.findElement(By.id("loginFrm_loginname"));
        Loginname.sendKeys(username);
    }

    @And("je saisie la password {string}")
    public void jeSaisieLaPassword(String password) {
        WebElement Password=driver.findElement(By.id("loginFrm_password"));
        Password.sendKeys(password);

    }

    @And("je clique sur le btn login")
    public void jeCliqueSurLeBtnLogin() {
        WebElement BoutonLogin=driver.findElement(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button"));
        BoutonLogin.click();
    }

    @Then("je rediriges ver la page home")
    public void jeRedirigesVerLaPageHome() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://automationteststore.com/index.php?rt=account/account";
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
