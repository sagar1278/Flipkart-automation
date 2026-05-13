package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {

    private WebDriver driver;
    private WebDriverWait wait;

    public Wrappers(WebDriver driver) {

        this.driver = driver;

        this.wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    // Wrapper to navigate to a URL
    public void navigateTo(String url) {

        driver.get(url);
    }

    public WebElement waitForVisible(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }
    // Wrapper for click if element is present and clickable
    public void click(By locator) {

        WebElement element = waitForClickable(locator);

        try {

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].scrollIntoView(true);",
                            element
                    );

            element.click();

        } catch (ElementClickInterceptedException e) {

            ((JavascriptExecutor) driver)
                    .executeScript(
                            "arguments[0].click();",
                            element
                    );
        }
    }

    public void type(By locator, String text) {

        WebElement element = waitForVisible(locator);

        element.clear();

        element.sendKeys(text);
    }
    //   Wrapper for type and enter text in a field and submit it by pressing Enter key
    public void typeAndEnter(By locator, String text) {

        WebElement element = waitForVisible(locator);

        element.clear();

        element.sendKeys(text);

        element.sendKeys(Keys.ENTER);
    }

    public String getText(By locator) {

        return waitForVisible(locator)
                .getText()
                .trim();
    }

    public List<WebElement> findElements(By locator) {

        return driver.findElements(locator);
    }

    public boolean isElementPresent(By locator) {

        try {

            driver.findElement(locator);

            return true;

        } catch (NoSuchElementException e) {

            return false;
        }
    }
    // Wrapper for click if element is present and visible
    public void clickIfPresent(By locator) {

        try {

            if (isElementPresent(locator)) {

                WebElement element =
                        driver.findElement(locator);

                if (element.isDisplayed()
                        && element.isEnabled()) {

                    try {

                        element.click();

                    } catch (ElementClickInterceptedException e) {

                        ((JavascriptExecutor) driver)
                                .executeScript(
                                        "arguments[0].click();",
                                        element
                                );
                    }
                }
            }

        } catch (Exception ignored) {
        }
    }

    public void waitForSeconds(long milliseconds) {

        try {

            java.util.concurrent.TimeUnit.MILLISECONDS
                    .sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}