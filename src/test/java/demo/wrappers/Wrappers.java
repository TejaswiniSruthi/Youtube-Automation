package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    private ChromeDriver driver;
    private WebDriverWait wait;

    public Wrappers(ChromeDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean openUrl(String url, String text){
        try{
            driver.get(url);
            wait.until(ExpectedConditions.urlContains(text));
            return driver.getCurrentUrl().contains(text);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean clickItem(By locator){
        try{
            WebElement item = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator));
            item.click();
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public WebElement getElement(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> getElements(By locator){
        try{
            Thread.sleep(1000);
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
            return driver.findElements(locator);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public String getText(By locator){
        return getElement(locator).getText();
    }

    public void waitVisible(By locator){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void clickRightArrow(By locator){
        try{
            while (true){
                WebElement arrow = wait.until(
                        ExpectedConditions.presenceOfElementLocated(locator));
                if(!arrow.isDisplayed()) break;
                arrow.click();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void printText(By locator){
        System.out.println(getText(locator));
    }

}
