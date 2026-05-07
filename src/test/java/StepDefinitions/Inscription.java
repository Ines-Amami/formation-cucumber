package StepDefinitions;

//import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Inscription {
    WebDriver driver;

    @Given("je suis sur le suite automation test store")
    public void je_suis_sur_le_suite_automation_test_store() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationteststore.com/");
    }

    @When("je clique sur le bouton login register")
    public void jeCliqueSurLeBoutonLoginRegister() {
        WebElement BtnLogin=driver.findElement(By.xpath("//*[@id=\"customer_menu_top\"]/li/a"));
        BtnLogin.click();
    }

    @And("je clique sur le bouton continue")
    public void jeCliqueSurLeBoutonContinue() {
        WebElement BtnContinue=driver.findElement(By.xpath("//*[@id=\"accountFrm\"]/fieldset/button"));
        BtnContinue.click();
    }

    @And("je saisie first name")
    public void jeSaisieFirstName() {
        WebElement FirstName=driver.findElement(By.id("AccountFrm_firstname"));
        FirstName.sendKeys("Iness");
    }

    @And("je saisie last name")
    public void jeSaisieLastName() {
        WebElement LastName=driver.findElement(By.id("AccountFrm_lastname"));
        LastName.sendKeys("Amami");
    }

    @And("je saisie mail")
    public void jeSaisieMail() {
        WebElement Mail=driver.findElement(By.id("AccountFrm_email"));
        Mail.sendKeys("amamiiiness@gmail.com");

    }

    @And("je saisie telephone")
    public void jeSaisieTelephone() {
        WebElement Telephone=driver.findElement(By.id("AccountFrm_telephone"));
        Telephone.sendKeys("96583945");
    }

    @And("je saisie company")
    public void jeSaisieCompany() {
        WebElement Company=driver.findElement(By.id("AccountFrm_company"));
        Company.sendKeys("Empire");
    }

    @And("je saisie adresse")
    public void jeSaisieAdresse() {
        WebElement Adresse=driver.findElement(By.id("AccountFrm_address_1"));
        Adresse.sendKeys("Gremda");
    }

    @And("je saisie city")
    public void jeSaisieCity() {
        WebElement City=driver.findElement(By.id("AccountFrm_city"));
        City.sendKeys("Sfax");
    }
    @And("je saisie country")
    public void jeSaisieCountry() {
        WebElement Country=driver.findElement(By.id("AccountFrm_country_id"));
        Select select=new Select(Country);
        select.selectByVisibleText("Tunisia");
    }
    @And("je saisie region")
    public void jeSaisieRegion() {
        WebElement Region=driver.findElement(By.id("AccountFrm_zone_id"));
        Select select1=new Select(Region);
        select1.selectByVisibleText("Sfax");
    }
    @And("je saisie zipcode")
    public void jeSaisieZipcode() {
        WebElement Zipcode=driver.findElement(By.id("AccountFrm_postcode"));
        Zipcode.sendKeys("3062");
    }
    @And("je saisie loginname")
    public void jeSaisieLoginname() {
        WebElement Loginname=driver.findElement(By.id("AccountFrm_loginname"));
        Loginname.sendKeys("iinessamami");
    }

    @And("je saisie password")
    public void jeSaisiePassword() {
        WebElement password=driver.findElement(By.id("AccountFrm_password"));
        password.sendKeys("123ines");
    }

    @And("je saisiepassword confirm")
    public void jeSaisiepasswordConfirm() {
        WebElement confirmpassword=driver.findElement(By.id("AccountFrm_confirm"));
        confirmpassword.sendKeys("123ines");
    }

    @And("je clique sur le bouton subscribe")
    public void jeCliqueSurLeBoutonSubscribe() {
        WebElement BtnSubscribe=driver.findElement(By.id("AccountFrm_newsletter1"));
        BtnSubscribe.click();
    }

    @And("je clique sur le bouton policy privacy")
    public void jeCliqueSurLeBoutonPolicyPrivacy() {
        WebElement PolicyPrivacy=driver.findElement(By.id("AccountFrm_agree"));
        PolicyPrivacy.click();
    }

    @And("je clique sur le bouton final")
    public void jeCliqueSurLeBoutonFinal() {
        WebElement BtnFinal=driver.findElement(By.xpath("//*[@id=\"AccountFrm\"]/div[5]/div/div/button"));
        BtnFinal.click();
    }


    @Then("je redirige vers la page home")
    public void jeRedirigeVersLaPageHome() {
        String Resultatattendu=driver.getCurrentUrl();
        String Resultatobtenu="https://automationteststore.com/index.php?rt=account/success";
        if (Resultatobtenu.equals(Resultatattendu)){
            System.out.println("test passed");
        }
        else {
            System.out.println("test failed");
        }
        WebElement PageHome=driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div[1]/div/div/section/a"));
        PageHome.click();

    }
}
