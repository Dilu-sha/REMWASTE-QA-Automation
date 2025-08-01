package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidLoginTest {

    public static WebDriver driver;

    public static void main(String[] args) {

        driver = new ChromeDriver();

        driver.get("http://localhost:3000");

        WebElement username = driver.findElement(By.xpath("//input[@placeholder='Username']"));
        WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));

        username.clear();
        username.sendKeys("wronguser");

        password.clear();
        password.sendKeys("wrongpass");

        loginBtn.click();

        // Check error message
        WebElement errorMsg = driver.findElement(By.xpath("//*[@id=\"root\"]/div/form/p"));

        if (errorMsg.isDisplayed()) {
            System.out.println("Invalid login test PASSED: Error message shown.");
        } else {
            System.out.println("Invalid login test FAILED: No error message.");
        }

        driver.quit();
    }
}
