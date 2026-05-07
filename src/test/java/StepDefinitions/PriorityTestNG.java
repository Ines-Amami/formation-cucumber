package StepDefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PriorityTestNG {
    WebDriver driver;
    @BeforeTest
    public void Setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        System.out.println("Hello");
    }
    @Test(priority=1)
    public void test1(){
        System.out.println("First-test");
    }
    @Test(priority=2)
    public void test2(){
        System.out.println("Second-test");
    }
    @Test(priority=0)
    public void test3(){
        System.out.println("Third-test");
    }
    @Test
    public void test4(){
        System.out.println("Last-test");
    }
    @Test(dependsOnMethods = {"test3"})
    public void test5(){
        System.out.println("test five");
    }
}
