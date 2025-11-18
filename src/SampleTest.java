import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTest {
    public static void main(String[] args) throws Exception {

        // ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        long start = System.currentTimeMillis();

        driver.get("https://www.example.com/");
        driver.findElement(By.tagName("h1"));

        long end = System.currentTimeMillis();
        long total = end - start;

        System.out.println("Total Time: " + total);

        driver.quit();
    }
}
