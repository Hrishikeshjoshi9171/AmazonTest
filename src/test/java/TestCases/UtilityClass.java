package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UtilityClass {
	WebDriver driver;
    WebDriverWait wait;

    public UtilityClass(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickFilter(String filterText) {
        WebElement filter = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='" + filterText + "']")));
        filter.click();
    }

    public void clickBrandFilter(String brandName) {
    	WebElement brand = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format("//span[text()=\"Titan\"]//..//i[@class=\"a-icon a-icon-checkbox\"]", brandName))));
		brand.click();
    }

}
