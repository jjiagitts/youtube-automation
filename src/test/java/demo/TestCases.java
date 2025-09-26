package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;
        JavascriptExecutor js;
        String url = "https://www.youtube.com/";
        Wrappers wrapper;
        WebDriverWait wait;
        SoftAssert softAssert;

        @Test(enabled = true, priority = 1)
        public void testCase01() throws InterruptedException {
                System.out.println("Start testCase01");
                wrapper.goToURLAndWait(driver, url);
                String currentURL = driver.getCurrentUrl();                     
    
                Assert.assertEquals(currentURL, url, "URL is not matching");
                Thread.sleep(3000);
                WebElement overflow_button = driver.findElement(By.xpath("//*[@id=\'guide-button\']"));
                 overflow_button.click();
                 Thread.sleep(3000);
                WebElement aboutElement = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
                wrapper.click(aboutElement,driver);
               

                // WebElement aboutElement = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
                // wrapper.click(aboutElement,driver);
                WebElement msgElement = driver
                                .findElement(By.xpath("//section[@class='ytabout__content']"));
                js.executeScript("arguments[0].scrollIntoView(true)", msgElement);
           
                wait.until(ExpectedConditions.visibilityOf(msgElement));
                String msgText = msgElement.getText();
          
                System.out.println(msgText);
                System.out.println("End testCase01");

        }

        @Test(enabled = true, priority = 2)
        public void testCase02() throws InterruptedException {
                System.out.println("Start testCase02");
                wrapper.goToURLAndWait(driver, url);
                WebElement overflow_button = driver.findElement(By.xpath("//*[@id=\'guide-button\']"));
                overflow_button.click();
                Thread.sleep(3000);
                WebElement moviesElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//a[@title='Movies']")));
            
                wrapper.click(moviesElement, driver);
                System.out.println("Applying thred sleep for 3 sec");
                Thread.sleep(3000);
          
                WebElement topSellingContainer = driver
                                .findElement(By.xpath("//div[@id='dismissible'][.//span[text()='Top selling']]"));
                WebElement arrowforTopSelling = topSellingContainer
                                .findElement(By.xpath(".//button[contains(@aria-label, 'Next')]"));
                js.executeScript("arguments[0].scrollIntoView(true)", arrowforTopSelling);
                wait.until(ExpectedConditions.visibilityOf(arrowforTopSelling));
          
                wrapper.clickArrowUntilDisapear(arrowforTopSelling, driver);
            
                List<WebElement> allMovies = topSellingContainer.findElements(By
                                .xpath(".//ytd-grid-movie-renderer[contains(@class, 'style-scope yt-horizontal-list-renderer')]"));
           
                WebElement lastMovie = allMovies.get(allMovies.size() - 1);
       
                WebElement ratingElement = lastMovie
                                .findElement(By.xpath(
                                                ".//div[@class='badge  badge-style-type-simple style-scope ytd-badge-supported-renderer style-scope ytd-badge-supported-renderer']/p"));
          
                String ratingText = ratingElement.getText().trim();
                System.out.println(ratingText);
           
                softAssert.assertTrue(
                                ratingText.equals("A") ||
                                                ratingText.equals("U/A") ||
                                                ratingText.equals("U") ||
                                                ratingText.equals("U/A13+") ||
                                                ratingText.equals("U/A16+"),
                                "Movie rating is not marked as one of the valid ratings: 'A','U/A','U','U/A13+','U/A16+'");
                List<String> validCategories = Arrays.asList("Comedy", "Animation", "Drama");
           
                String categoryTextRaw = lastMovie.findElement(By.xpath(
                                ".//span[@class='grid-movie-renderer-metadata style-scope ytd-grid-movie-renderer']"))
                                .getText().trim();
                String category = categoryTextRaw.split("[^A-Za-z]")[0].trim();
                System.out.println(category);
          
                softAssert.assertTrue(validCategories.contains(category), "Movie category is invalid: " + category);
                softAssert.assertAll();
                System.out.println("End testCase02");

        }

        @Test(enabled = true, priority = 3)
        public void testCase03() throws InterruptedException {
                System.out.println("Start testCase03");
                wrapper.goToURLAndWait(driver, url);
                WebElement overflow_button = driver.findElement(By.xpath("//*[@id=\'guide-button\']"));
                overflow_button.click();
                Thread.sleep(3000);
                WebElement musicElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                                "//yt-formatted-string[@class='title style-scope ytd-guide-entry-renderer'][normalize-space()='Music']")));
                wrapper.click(musicElement, driver);
                System.out.println("Applying thred sleep for 3 sec");
                Thread.sleep(3000);
            
                WebElement indasHitContainer = driver.findElement(By.xpath(
                                "//div[@id='dismissible'][.//span[contains(text(), \"India's Biggest Hits\")]]"));
         
                js.executeScript("arguments[0].scrollIntoView(true)", indasHitContainer);
             
                List<WebElement> albums = indasHitContainer.findElements(By.xpath(".//ytd-rich-item-renderer"));
            
                List<WebElement> displayedAlbums = new ArrayList<>();
                for (WebElement album : albums) {
                        if (album.isDisplayed()) {
                                displayedAlbums.add(album);
                        }
                }
            
                WebElement rightMostAlbum = displayedAlbums.get(displayedAlbums.size() - 1);
           
                String playlistName = rightMostAlbum.findElement(By.xpath(
                                ".//span[@class='yt-core-attributed-string yt-core-attributed-string--white-space-pre-wrap']"))
                                .getText();
                System.out.println("Rightmost playlist name: " + playlistName);
             

                String numOfTrackText = rightMostAlbum.findElement(By.xpath(".//div[@class='yt-badge-shape__text']"))
                                .getText();
            
                int numOfTracks = Integer.parseInt(numOfTrackText.replaceAll("\\D+", ""));
      
                softAssert.assertTrue(numOfTracks <= 50, "Track count is more than 50");
                softAssert.assertAll();
                System.out.println("End testCase03");

        }

        @Test(enabled = true, priority = 4)
        public void testCase04() throws InterruptedException {
                boolean status = false;
              
                System.out.println("Start testCase04");
            
                wrapper.goToURLAndWait(driver, url);
                WebElement overflow_button = driver.findElement(By.xpath("//*[@id=\'guide-button\']"));
                overflow_button.click();
                Thread.sleep(3000);
                          
                WebElement newsElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
                                "//yt-formatted-string[@class='title style-scope ytd-guide-entry-renderer'][normalize-space()='News']")));
                wrapper.click(newsElement, driver);
                System.out.println("Applying thred sleep for 3 sec");
                Thread.sleep(3000);
                
                



                Thread.sleep(5000);
                WebElement latestNewsList = Wrappers.reqSection(driver, "Latest news posts");
                Thread.sleep(5000);
                List<WebElement> latestNews = Wrappers.listNews(driver,
                                By.xpath(".//ytd-post-renderer"));
                Thread.sleep(2000);
                Wrappers.titleBody(driver, latestNews);

                // Print the number of likes on all 3 of them.

                int sumLike = Wrappers.sumLikeElements(latestNews,
                                By.xpath(".//span[@id='vote-count-middle']"));

                System.out.println("Sum of likes on all 3 of them: " + sumLike);

                Thread.sleep(2000);
             
                System.out.println("Test case 04 ended");
        }
            
        
        @Test(enabled = true, priority = 5)
        public void testCase05() throws InterruptedException {
                System.out.println("Start testCase05");
                // storing all the text to be searched into a array
                String[] searchItems = { "Movies", "Music", "Games", "India", "UK" };
                // running loop for all the searchItems
                for (String keyword : searchItems) {
                        wrapper.goToURLAndWait(driver, url);
                        System.out.println("\nSearching for: " + keyword);
                        WebElement searchBox = wait
                                        .until(ExpectedConditions.elementToBeClickable(
                                                        By.xpath("//input[@name='search_query']")));
                        wrapper.sendKeys(searchBox, keyword);
                        searchBox.sendKeys(Keys.ENTER);
                        System.out.println("waiting for page load for 3 secound");
                        Thread.sleep(3000); // initial wait after search
                        // initalizing totalVies and scroll
                        long totalViews = 0;
                        int scrolls = 0;
                        // if views is >= 10cr will stop
                        while (totalViews < 100_000_000) {
                                // getting all the views element into a list
                                List<WebElement> viewElements = driver
                                                .findElements(By.xpath("//span[contains(text(),'views')]"));
                                // rinning loop for each views element
                                for (WebElement element : viewElements) {
                                        String text = element.getText().toLowerCase();
                                        // for each element it will convert the text into numeric value according to the
                                        // condition and store in totalViews
                                        totalViews += wrapper.convertViewsToNumber(text);
                                        // it will break the loop when we reached 10 cr
                                        if (totalViews >= 100000000)
                                                break;
                                }
                                System.out.println("views so far: " + totalViews);
                                js.executeScript("window.scrollTo(0, document.documentElement.scrollHeight);");
                                Thread.sleep(2000); // Wait for new content to load
                                scrolls++;
                                if (scrolls > 20) {
                                        System.out.println("Too many scrolls, breaking for keyword: " + keyword);
                                        break;
                                }
                        }
                        System.out.println("Reached 10 Crores+ views for: " + keyword);
                }
                System.out.println("End testCase05");
        }
// run before method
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
                js = (JavascriptExecutor) driver;
                softAssert = new SoftAssert();
                wrapper = new Wrappers();
                wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}