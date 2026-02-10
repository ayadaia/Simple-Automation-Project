package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestClass {

    @Test
    public void test(){

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");

        WebElement textInput = driver.findElement(By.id("my-text-id"));
        Assert.assertTrue(textInput.isEnabled());
        textInput.sendKeys("aya");

        WebElement password = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[2]/input"));
        Assert.assertTrue(password.isEnabled());
        password.sendKeys("1234");

        WebElement textArea = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[3]/textarea"));
        Assert.assertTrue(textArea.isEnabled());
        textArea.sendKeys(" hello in web form");

        WebElement input = driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[4]/input"));
        Assert.assertFalse(input.isEnabled());

        WebElement dropdown = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[1]/select"));
        dropdown.click();

        WebElement option = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[1]/select/option[2]"));
        option.click();

        WebElement checkbox = driver.findElement(By.id("my-check-2"));
        checkbox.click();
        Assert.assertTrue(checkbox.isSelected());

        WebElement submit = driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/button"));
        submit.click();


    }
}
