               package StepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Background {
    WebDriver driver;
    @Given("Je me rends sur le site SwagLabs")
    public void je_me_rends_sur_le_site_swag_labs() {
        driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @When("Je saisie le username")
    public void jeSaisieLeUsername() {
        WebElement Username = driver.findElement(By.id("user-name"));
        Username.sendKeys("standard_user");
    }

    @And("Je saisie le password")
    public void jeSaisieLePassword() {
        WebElement Password = driver.findElement(By.id("password"));
        Password.sendKeys("secret_sauce");
    }

    @And("Je clique sur le bouton login")
    public void jeCliqueSurLeBoutonLogin() {
        WebElement BtnLogin= driver.findElement(By.id("login-button"));
        BtnLogin.click();
    }

    @Then("La page des produit s'affiche")
    public void laPageDesProduitSAffiche() {
        String resultatattendu=driver.getCurrentUrl();
        if (resultatattendu.equals("https://www.saucedemo.com/inventory.html")){
            System.out.println("test passed");}
        else {
            System.out.println("test failed");}

    }

    @When("Je clique sur le bouton AddTOCart du produit BackPack")
    public void jeCliqueSurLeBoutonAddTOCartDuProduitBackPack() {
WebElement BackPack=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
BackPack.click();
    }

    @And("Je clique sur le bouton AddTOCart du produit T-Shirt")
    public void jeCliqueSurLeBoutonAddTOCartDuProduitTShirt() {
        WebElement TShirt=driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
        TShirt.click();

    }

    @Then("Les produit s ajout dans le panier")
    public void lesProduitSAjoutDansLePanier() {
        WebElement badgeelement=driver.findElement(By.className("shopping_cart_badge"));
        assert badgeelement.getText().equals("2");
    }

    @When("Je clique sur panier")
    public void jeCliqueSurPanier() {
        WebElement cart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a/span"));
        cart.click();
    }

    @And("Je clique sur le bouton remove")
    public void jeCliqueSurLeBoutonRemove() {
        WebElement remove2= driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt"));
        remove2.click();
    }

    @Then("Le produit sera supprime du panier")
    public void leProduitSeraSupprimeDuPanier() {
        WebElement badgeelement=driver.findElement(By.className("shopping_cart_badge"));
        assert badgeelement.getText().equals("1");
    }

    @When("Je clique sur l icone panier")
    public void jeCliqueSurLIconePanier() {
        WebElement cart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a/span"));
        cart.click();
    }

    @And("Je clique  sur le bouton checkout")
    public void jeCliqueSurLeBoutonCheckout() {
        WebElement checkoutButton=driver.findElement(By.id("checkout"));
        checkoutButton.click();
    }

    @When("Je rempli le firstname")
    public void jeRempliLeFirstname() {
        WebElement firstname=driver.findElement(By.id("first-name"));
        firstname.sendKeys("ines");
    }

    @And("je saisie le lastname")
    public void jeSaisieLeLastname() {
        WebElement lastname=driver.findElement(By.id("last-name"));
        lastname.sendKeys("Amami");
    }

    @And("je saisie le code postal")
    public void jeSaisieLeCodePostal() {
        WebElement postalcode=driver.findElement(By.id("postal-code"));
        postalcode.sendKeys("3062");
    }

    @And("je clique sur le bouton continu")
    public void jeCliqueSurLeBoutonContinu() {
        WebElement boutoncontinue=driver.findElement(By.id("continue"));
        boutoncontinue.click();
    }

    @Then("une page overview s affiche")
    public void unePageOverviewSAffiche() {
        String overviewpage=driver.getCurrentUrl();
        if (overviewpage.equals("https://www.saucedemo.com/checkout-step-two.html")){
            System.out.println("test passed");}
        else  {
            System.out.println("test failed");}
    }

    @When("je clique sur le bouton finish")
    public void jeCliqueSurLeBoutonFinish() {
        WebElement boutonfinish=driver.findElement(By.id("finish"));
        boutonfinish.click();
    }

    @And("je clique sur le bouton BackHome")
    public void jeCliqueSurLeBoutonBackHome() {
        WebElement boutonbackhome=driver.findElement(By.id("back-to-products"));
        boutonbackhome.click();
    }

    @Then("Je retourne vers la page du produit")
    public void jeRetourneVersLaPageDuProduit() {
        String pageduproduit=driver.getCurrentUrl();
        if (pageduproduit.equals("https://www.saucedemo.com/inventory.html")){
            System.out.println("test passed");}
        else  {
            System.out.println("test failed");}

    }


}
