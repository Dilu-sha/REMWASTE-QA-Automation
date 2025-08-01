package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditTodoTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://localhost:3000");

            // Login first
            WebElement username = driver.findElement(By.xpath("//*[@id='root']/div/form/input[1]"));
            WebElement password = driver.findElement(By.xpath("//*[@id='root']/div/form/input[2]"));
            WebElement loginBtn = driver.findElement(By.xpath("//*[@id='root']/div/form/button"));

            username.sendKeys("admin");
            password.sendKeys("1234");
            loginBtn.click();

            // Wait for page to load
            Thread.sleep(2000);

            // Click the first Edit button
            WebElement editBtn = driver.findElement(By.xpath("//li[1]/button[1]"));
            editBtn.click();

            Thread.sleep(1000); // Let input appear

            // Find the input field that appears
            WebElement editInput = driver.findElement(By.xpath("//li[1]/input"));
            editInput.clear();
            editInput.sendKeys("Buy fruits");

            // Click the Save button
            WebElement saveBtn = driver.findElement(By.xpath("//li[1]/button[1]")); // now Save replaces Edit at index 1
            saveBtn.click();

            Thread.sleep(1000); // Let update reflect

            // Verify the text is updated
            WebElement updatedText = driver.findElement(By.xpath("//li[1]"));
            if (updatedText.getText().contains("Buy fruits")) {
                System.out.println("Edit test PASSED: Todo updated successfully.");
            } else {
                System.out.println("Edit test FAILED: Todo text not updated.");
            }

        } catch (Exception e) {
            System.out.println("Test FAILED with exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
