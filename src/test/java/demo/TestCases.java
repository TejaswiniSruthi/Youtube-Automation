package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;
        Wrappers wrap;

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

                wrap = new Wrappers(driver);
        }

        @Test
        public void testCase01() throws InterruptedException {
                System.out.println("START - Test Case 01");

                Assert.assertTrue(
                        wrap.openUrl("https://youtube.com/","youtube")
                );

                wrap.clickItem(By.xpath("//a[text()='About']"));

                System.out.println("Content on About Page");
                wrap.printText(By.className("ytabout__content"));

                Thread.sleep(3000);
                System.out.println("END - Test Case 01");
        }

        @Test
        public void testCase02() throws InterruptedException {
                System.out.println("START - Test Case 02");

                Assert.assertTrue(wrap.openUrl("https://youtube.com/","youtube.com"));

                SoftAssert soft = new SoftAssert();

                soft.assertTrue(
                        wrap.clickItem(By.xpath("//yt-formatted-string[text()='Movies']"))
                );

                wrap.clickRightArrow(
                        By.xpath("//div[@id='right-arrow']//button[@aria-label='Next']")
                );

                List<WebElement> movieList = driver.findElements(By.xpath(
                        "//a[contains(@href,'/watch?') and not(contains(@id,'thumbnail'))]"
                ));

                WebElement category = movieList.get(movieList.size()-1);
                String categoryTxt = category.getText();

                soft.assertTrue(
                        categoryTxt.contains("Comedy") ||
                                categoryTxt.contains("Animation") ||
                                categoryTxt.contains("Drama")
                );

                WebElement rating = category.findElement(By.xpath(
                        "(following-sibling::*[1]//badge-shape//div[not(contains(text(),'Buy or rent'))])[2]"
                ));

                String ratingTxt = rating.getText();
                soft.assertTrue(ratingTxt.equals("A"));

                System.out.println("Rating checked: " + ratingTxt);

                soft.assertAll();
                Thread.sleep(3000);
                System.out.println("END - Test Case 02");
        }

        @Test
        public void testCase03() throws InterruptedException {
                System.out.println("START - Test Case 03");

                Assert.assertTrue(wrap.openUrl("https://youtube.com/","youtube.com"));

                SoftAssert soft = new SoftAssert();

                soft.assertTrue(
                        wrap.clickItem(By.xpath("//yt-formatted-string[text()='Music']"))
                );

                wrap.waitVisible(By.xpath(
                        "//ytd-rich-item-renderer[not(@hidden)]"));

                List<WebElement> playlists = wrap.getElements(By.xpath(
                        "//span[text()=\"India's Biggest Hits\"]" +
                                "/ancestor::div[@id = 'rich-shelf-header-container']" +
                                "/following-sibling::div[@id='contents-container']" +
                                "//ytd-rich-item-renderer[not(@hidden)]"
                ));

                WebElement rightMost = playlists.get(playlists.size()-1);

                String playlistName = rightMost.findElement(By.xpath(
                        ".//a[contains(@href,'/playlist?')]//span[@role]"
                )).getText();

                System.out.println("Right most playlist: " + playlistName);

                String songCount = rightMost.findElement(
                        By.xpath("//div[@class='yt-badge-shape__text']")
                ).getText();

                int count = Integer.parseInt(songCount.substring(0,2));

                soft.assertTrue(count <= 50);

                System.out.println("Tracks listed: " + count);

                soft.assertAll();
                Thread.sleep(2000);
                System.out.println("END - Test Case 03");
        }

        @Test
        public void testCase04() throws InterruptedException {
                System.out.println("START - Test Case 04");

                Assert.assertTrue(wrap.openUrl("https://youtube.com/","youtube.com"));

                wrap.clickItem(By.xpath("//yt-formatted-string[text()='Show more']"));

                SoftAssert soft = new SoftAssert();

                soft.assertTrue(
                        wrap.clickItem(By.xpath("//yt-formatted-string[text()='News']"))
                );

                wrap.waitVisible(By.xpath(
                        "//yt-formatted-string[@id='home-content-text']"));

                List<WebElement> latestNews = driver.findElements(By.xpath(
                        "//span[text()='Latest news posts']" +
                                "/ancestor::div[@id = 'rich-shelf-header-container']" +
                                "/following-sibling::div[@id='contents-container']" +
                                "//ytd-post-renderer"
                ));

                int i=0;
                for(WebElement ele: latestNews){
                        if(i==3) break;
                        i++;

                        String title = ele.findElement(By.xpath(
                                ".//yt-formatted-string[@id = 'home-content-text']//span[1]"
                        )).getText();

                        System.out.println("Title: " + title);

                        try{
                                String likes = ele.findElement(
                                        By.xpath(".//span[@id='vote-count-middle']")
                                ).getText();
                                System.out.println("Likes: " + likes);
                        } catch (NoSuchElementException e) {
                                System.out.println("Likes: 0");
                        }
                }

                Thread.sleep(3000);
                System.out.println("END - Test Case 04");
        }

        @Test
        public void testCase05() {
                System.out.println("START - Test Case 05");
                Wrappers wrap = new Wrappers(driver);
                Boolean status = wrap.openUrl("https://youtube.com/","youtube");
                Assert.assertTrue(status, "URL opened!");
                System.out.println("END - Test Case 05\n");
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}