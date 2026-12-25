package e2e;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.Files;
import java.nio.file.Path;

class FeedbackE2ETest {
    private static final String BASE_URL =
            System.getProperty("baseUrl", "http://localhost:3000");

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1280,1200");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void submitFeedback(String name, String message) {
        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.id("message")).sendKeys(message);
        driver.findElement(By.id("submit")).click();
    }

    private void saveScreenshot(String filename) throws Exception {
        Files.createDirectories(Path.of("screenshots"));
        Files.copy(
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath(),
                Path.of("screenshots", filename),
                java.nio.file.StandardCopyOption.REPLACE_EXISTING);
    }

    @Test
    void submittedFeedbackAppearsInTheList() throws Exception {
        String message = "Very caring staff " + System.currentTimeMillis();
        submitFeedback("Selenium Tester", message);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("feedback-list"), message));
        saveScreenshot("feedback-ui.png");
        driver.get(BASE_URL + "/api/feedback");
        saveScreenshot("feedback-api.png");
    }

    @Test
    void emptyFormShowsAnErrorMessage() throws Exception {
        driver.findElement(By.id("submit")).click();
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("error"))).getText();
        assertTrue(text.contains("Please enter your name and a message"));
        saveScreenshot("feedback-validation.png");
    }

    @Test
    void feedbackIsStillThereAfterReload() throws Exception {
        String message = "Clean ward " + System.currentTimeMillis();
        submitFeedback("Selenium Tester", message);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("feedback-list"), message));
        driver.navigate().refresh();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("feedback-list"), message));
        saveScreenshot("feedback-reload.png");
    }
}
