package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.browsingcontext.Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.beans.Transient;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;

import demo.wrappers.Films;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import dev.failsafe.internal.util.Assert;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("start of testcase 01");
        driver.get("https://www.scrapethissite.com/pages/");
        // navigate to hockey page
        driver.findElement(By.linkText("Hockey Teams: Forms, Searching and Pagination")).click();
        System.out.println("navigation to hockey page successful");
        // explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));

        // Arraylist of Hashmap
        ArrayList<HashMap<String, Object>> inputData = new ArrayList<>();

        for (int page = 0; page < 4; page++) {
            By parentElementLocator = By.xpath("//tr[@class='team']");

            // Fetch and store the data which returns list of hashmap
            List<HashMap<String, Object>> pageData = Wrappers.fetchDataToStoreInMap(parentElementLocator, driver);
            inputData.addAll(pageData);

            // Navigate to next page
            Wrappers.NavigateToNextPage(driver);

        }
        // Converting map to a JSON payload as string
        ObjectMapper mapper = new ObjectMapper();
        try {
            String jsondata = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(inputData);
            System.out.println("JSon in good vertical format: " + jsondata);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        String userDir = System.getProperty("user.dir");

        // Writing JSON on a file
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(userDir + "\\src\\test\\resources\\hockey-team-data.json"), inputData);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("End of testcase 01: Data scrap completed");
    }

    @Test
    public void testCase02() {
        Boolean status = false;
        System.out.println("start of the testcase 02");
        List<Films> inputData = new ArrayList<>();
        driver.get("https://www.scrapethissite.com/pages/");
        // Step: navigate to the page oscar winning films page
        WebElement filmsPageWebeElement = driver.findElement(By.linkText("Oscar Winning Films: AJAX and Javascript"));
        Wrappers.clickAction(filmsPageWebeElement);
        // Step: calling wrapper method to fetch and store the data in the json
        status = Wrappers.fetchdataTostoreInObject("2015", driver);
        // Checking for assertion
        Assert.isTrue(status, "Web scrap for films failed As Json file is emppty");

        // Step: calling wrapper method to fetch and store the data in the json
        status = Wrappers.fetchdataTostoreInObject("2014", driver);
        // Checking for assertion
        Assert.isTrue(status, "Web scrap for films failed As Json file is emppty");

        // Step: calling wrapper method to fetch and store the data in the json
        status = Wrappers.fetchdataTostoreInObject("2013", driver);
        // Checking for assertion
        Assert.isTrue(status, "Web scrap for films failed As Json file is emppty");

        // Step: calling wrapper method to fetch and store the data in the json
        status = Wrappers.fetchdataTostoreInObject("2012", driver);
        // Checking for assertion
        Assert.isTrue(status, "Web scrap for films failed As Json file is emppty");

        // Step: calling wrapper method to fetch and store the data in the json
        status = Wrappers.fetchdataTostoreInObject("2011", driver);
        // Checking for assertion
        Assert.isTrue(status, "Web scrap for films failed As Json file is emppty");

        // Step: calling wrapper method to fetch and store the data in the json
        status = Wrappers.fetchdataTostoreInObject("2010", driver);
        // Checking for assertion
        Assert.isTrue(status, "Web scrap for films failed As Json file is emppty");
        System.out.println("End of TestCase02");

    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}