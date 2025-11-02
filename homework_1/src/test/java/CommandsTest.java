import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.findElement(By.xpath("//*[@id=\"input-example\"]/button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");

        String buttonText = driver.findElement(By.xpath("//*[@id=\"input-example\"]/button")).getText();
        if(buttonText.equals("Disable")) {
            System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");
        }

        driver.findElement(By.xpath("//*[@id=\"input-example\"]/input")).sendKeys("Bootcamp");
        driver.findElement(By.xpath("//*[@id=\"input-example\"]/input")).clear();

        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement columnA = driver.findElement(By.id("column-a"));
        WebElement columnB = driver.findElement(By.id("column-b"));

        int aY = columnA.getLocation().getY();
        int bY = columnB.getLocation().getY();

        if(aY == bY) {
            System.out.println("სვეტები A და B წარმატებით არიან გასწორებული");
        } else {
            System.out.println("სვეტები A და B არ არიან გასწორებული");
        }

        driver.quit();


    }

}