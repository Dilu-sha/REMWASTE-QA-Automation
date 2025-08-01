package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AddTodoTest {

    public static WebDriver driver;

    public static void main(String[] args) {
        driver = new ChromeDriver();
        driver.get("http://localhost:3000");

        // Login first
        WebElement username = driver.findElement(By.xpath("//*[@id='root']/div/form/input[1]"));
        WebElement password = driver.findElement(By.xpath("//*[@id='root']/div/form/input[2]"));
        WebElement loginBtn = driver.findElement(By.xpath("//*[@id='root']/div/form/button"));

        username.sendKeys("admin");
        password.sendKeys("1234");
        loginBtn.click();

        try {
            Thread.sleep(2000);

            // Add new todo item
            WebElement todoInput = driver.findElement(By.xpath("//input[@placeholder='New todo']"));
            WebElement addBtn = driver.findElement(By.xpath("//button[text()='Add']"));

            String newTodo = "Buy milk";
            todoInput.sendKeys(newTodo);
            addBtn.click();

            Thread.sleep(1000); // Wait for item to appear in list

            WebElement addedItem = driver.findElement(By.xpath("//li[contains(text(),'" + newTodo + "')]"));
            if (addedItem.isDisplayed()) {
                System.out.println("✅ Add Todo test PASSED: '" + newTodo + "' was added.");
            } else {
                System.out.println("❌ Add Todo test FAILED: '" + newTodo + "' not visible.");
            }

        } catch (Exception e) {
            System.out.println("❌ Add Todo test FAILED due to exception: " + e.getMessage());
        }

        //driver.quit();
    }
}
