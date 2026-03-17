package sit707_week2;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumOperations {

    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void officeworks_registration_page(String url) {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\DELL\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        try {
            driver.get(url);
            driver.manage().window().maximize();
            sleep(2);

            WebElement firstName = driver.findElement(By.id("firstname"));
            firstName.clear();
            firstName.sendKeys("Mohit");

            WebElement lastName = driver.findElement(By.id("lastname"));
            lastName.clear();
            lastName.sendKeys("Singh");

            WebElement phone = driver.findElement(By.id("phoneNumber"));
            phone.clear();
            phone.sendKeys("0431693511");

            WebElement email = driver.findElement(By.id("email"));
            email.clear();
            email.sendKeys("mohitdemo707@gmail.com");

            WebElement password = driver.findElement(By.id("password"));
            password.clear();
            password.sendKeys("12345"); // weak password on purpose

            sleep(2);

            WebElement createAccountBtn = driver.findElement(
                    By.xpath("//button[contains(text(),'Create account')]"));
            createAccountBtn.click();

            sleep(3);

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, new File("officeworks_registration.png"));

            sleep(2);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }

    public static void demoqa_registration_page(String url) {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\DELL\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        try {
            driver.get(url);
            driver.manage().window().maximize();
            sleep(2);

            WebElement firstName = driver.findElement(By.id("firstname"));
            firstName.clear();
            firstName.sendKeys("Mohit");

            WebElement lastName = driver.findElement(By.id("lastname"));
            lastName.clear();
            lastName.sendKeys("Singh");

            WebElement userName = driver.findElement(By.id("userName"));
            userName.clear();
            userName.sendKeys("mohit707demo");

            WebElement password = driver.findElement(By.id("password"));
            password.clear();
            password.sendKeys("12345"); // weak password on purpose

            sleep(2);

            WebElement registerBtn = driver.findElement(By.id("register"));
            registerBtn.click();

            sleep(3);

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, new File("alternative_registration.png"));

            sleep(2);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}