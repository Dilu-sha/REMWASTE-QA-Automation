package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static WebDriver driver;
    public static void main(String[] args) {

        driver = new ChromeDriver();

        driver.get("http://localhost:3000");

        WebElement username = driver.findElement(By.xpath("//input[@placeholder='Username']"));
        WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));

        username.sendKeys("admin");
        password.sendKeys("1234");
        loginBtn.click();
        try {
            Thread.sleep(2000); //
            WebElement todoHeader = driver.findElement(By.xpath("//h2[text()='Todo List']"));

            if (todoHeader.isDisplayed()) {
                System.out.println(" Valid login test PASSED: Navigated to todo list home page.");
            } else {
                System.out.println(" Valid login test FAILED: Todo list header not visible.");
            }
        } catch (Exception e) {
            System.out.println(" Valid login test FAILED: Todo list header not found.");
        }

        driver.quit();
    }
}