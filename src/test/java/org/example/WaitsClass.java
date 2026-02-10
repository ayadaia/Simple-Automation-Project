package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class WaitsClass {

    @Test
    public void test1(){

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebElement addtext = driver.findElement(By.id("adder"));
        Assert.assertTrue(addtext.isDisplayed());

        WebElement newinput = driver.findElement(By.id("reveal"));
        Assert.assertTrue(newinput.isDisplayed());

    }

    @Test
    public void test2(){

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");

        WebElement addtext = driver.findElement(By.id("adder"));
        addtext.click();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("box0")));
        Assert.assertTrue(element.isDisplayed());



    }

    @Test
    public void test3(){

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");

        WebElement newinput = driver.findElement(By.id("reveal"));
        newinput.click();

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("revealed")));
        element.click();
        element.sendKeys("aya");



    }
}
