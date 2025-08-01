package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteTodoTest {
    public static WebDriver driver;

    public static void main(String[] args) {
        driver = new ChromeDriver();
        driver.get("http://localhost:3000");

        // Login
        WebElement username = driver.findElement(By.xpath("//*[@id='root']/div/form/input[1]"));
        WebElement password = driver.findElement(By.xpath("//*[@id='root']/div/form/input[2]"));
        WebElement loginBtn = driver.findElement(By.xpath("//*[@id='root']/div/form/button"));

        username.sendKeys("admin");
        password.sendKeys("1234");
        loginBtn.click();

        try {
            Thread.sleep(2000);

            // Add a todo
            String todoText = "Delete me";
            WebElement todoInput = driver.findElement(By.xpath("//input[@placeholder='New todo']"));
            WebElement addBtn = driver.findElement(By.xpath("//button[text()='Add']"));

            todoInput.sendKeys(todoText);
            addBtn.click();

            Thread.sleep(1000);

            // Find the delete button next to the added todo
            WebElement deleteBtn = driver.findElement(By.xpath("//li[contains(text(),'" + todoText + "')]/button [2]"));

            deleteBtn.click();

            Thread.sleep(1000);

            boolean isDeleted = driver.findElements(By.xpath("//li[contains(text(),'" + todoText + "')]")).isEmpty();

            if (isDeleted) {
                System.out.println("✅ Delete Todo test PASSED: '" + todoText + "' was deleted.");
            } else {
                System.out.println("❌ Delete Todo test FAILED: '" + todoText + "' still visible.");
            }

        } catch (Exception e) {
            System.out.println("❌ Delete Todo test FAILED due to exception: " + e.getMessage());
        }

        //driver.quit();
    }
}
