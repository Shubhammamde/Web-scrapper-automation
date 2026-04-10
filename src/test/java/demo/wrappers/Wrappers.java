package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import dev.failsafe.internal.util.Assert;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public static void clickAction(WebElement ele) {
        try {
            ele.click();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Not able to perform click operation" + e.getMessage());
        }
    }

    public static Long getEpoch() {
        Long epoch = null;
        try {
            epoch = System.currentTimeMillis() / 1000;
            String date = new java.text.SimpleDateFormat("MM/dd/yyyy HH:mm:ss")
                    .format(new java.util.Date(1800000000 * 1000));

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }
        return epoch;

    }

    public static void NavigateToNextPage(WebDriver driver) {
        try {
            WebElement nextPage = driver.findElement(By.xpath("//a[@aria-label='Next']"));
            nextPage.click();
            Thread.sleep(2000);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("unable to navigate to the next page: " + e.getMessage());
        }
    }

    public static List<HashMap<String, Object>> fetchDataToStoreInMap(By Locator, WebDriver driver) {
        List<HashMap<String, Object>> list = new ArrayList<>();
        try {

            // iterating table data
            List<WebElement> parentElements = driver.findElements(Locator);
            for (WebElement row : parentElements) {
                String teamName = row.findElement(By.xpath(".//td[@class='name']")).getText().trim();
                String year = row.findElement(By.xpath(".//td[@class='year']")).getText().trim();
                String percentage = row.findElement(By.xpath(".//td[contains(@class,'pct')]")).getText().trim();
                // Converting percentage to double
                double winPercent = Double.parseDouble(percentage);

                if (winPercent < 0.4) {
                    HashMap<String, Object> data = new HashMap<>();
                    data.put("Epoch Time of Scrape", Instant.now().getEpochSecond());
                    data.put("Team Name", teamName);
                    data.put("Year", year);
                    data.put("Win Percentage", winPercent);
                    list.add(data);
                }
            }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("failed to fetch and store the data " + e.getMessage());
        }
        return list;
    }

    // Approach no 2
    // Wrapper for fetching and storing the data using pojo (Plain old java object)
    public static boolean fetchdataTostoreInObject(String year, WebDriver driver) {
        // list to store objects
        List<Films> data = new ArrayList<>();
        boolean status = false;
        try {
            WebElement yearEle = driver.findElement(By.id(year));
            clickAction(yearEle);
            // wait for the tabel to appear on screen
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));
            String yearText = year;
            Boolean isWinnerFlag = false;
            // Fetch and store 5 films data
            for (int i = 0; i < 5; i++) {
                List<WebElement> roWebElements = driver.findElements(By.xpath("//tr[@class='film']"));
                for (WebElement row : roWebElements) {
                    long Epochtime = getEpoch();
                    String Title = row.findElement(By.xpath(".//td[@class='film-title']")).getText();
                    String Nomination = row.findElement(By.xpath(".//td[@class='film-nominations']")).getText();
                    String Awards = row.findElement(By.xpath(".//td[@class='film-title']")).getText();
                    List<WebElement> imagedata = row.findElements(By.xpath(".//td[@class='film-best-picture']/i"));
                    if ((imagedata.size() > 0)) {
                        isWinnerFlag = true;
                    } else {
                        isWinnerFlag = false;
                    }
                    Films film = new Films(Epochtime, Title, Nomination, Awards, isWinnerFlag);
                    data.add(film);
                }
            }
            // Converting Java Object to a JSON payload as string and printing to the
            // console
            ObjectMapper mapper = new ObjectMapper();
            try {
                String Json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(data);
                System.out.println("joson in good format" + Json);
            } catch (JsonProcessingException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            // writing json to the file
            String userdir = System.getProperty("user.dir");
            File Jsonfile = new File(userdir + "\\src\\test\\resources\\" + yearText + "+Oscar-winner-data.json");
            try {
                mapper.writerWithDefaultPrettyPrinter().writeValue(Jsonfile, data);
                // Checking the length of file for assertion
                if (Jsonfile.length() != 0) {
                    status = true;
                } else {
                    status = false;
                }

            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("failed to fetch and store the data " + e.getMessage());
        }

        return status;
    }
}
