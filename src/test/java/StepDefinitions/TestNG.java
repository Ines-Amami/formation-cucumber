package StepDefinitions;


import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestNG {
    WebDriver driver;
    @BeforeTest
    public void Setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        System.out.println("Hello");
    }
    //@Test (timeout = 3000)
    @Test (enabled = false)
    public void test1(){
        driver.get("https://automationteststore.com/");

    }
    @Test
    public void test2(){

        System.out.println("Verification dans la page");
    }
    @Test
    public void test3(){
        System.out.println("Test Login Valide");

    }
    @AfterTest
    public void test4(){
        System.out.println("Bonjour");

    }

}
