import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstTest {

    WebDriver driver;

    public FirstTest(WebDriver driver){
        this.driver= driver;
    }
    static void main() {
        WebDriver driver= new ChromeDriver();
        FirstTest test= new FirstTest(driver);
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("gender-female")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Pratiksha");
        driver.findElement(By.id("LastName")).sendKeys("Upasani");
        driver.findElement(By.id("Email")).sendKeys("psha@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("pooja12");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("pooja12");
        driver.findElement(By.id("register-button")).click();
        test.close();
    }
    public void close() {
        driver.close();
    }
}
