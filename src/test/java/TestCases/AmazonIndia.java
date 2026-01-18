package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class AmazonIndia extends BaseClass {

	@Test
	public void FetchWatchDetails() throws InterruptedException {
		
		UtilityClass utils=new UtilityClass(driver,wait);
		
		// 1. Open Amazon India
		driver.get("https://www.amazon.in");

		// 2. Search for Wrist Watches
		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
		searchBox.sendKeys("Wrist Watches");
		searchBox.sendKeys(Keys.ENTER);

		// 3. Apply Filters

		// Display Type: Analogue
		utils.clickFilter("Analogue");

		// Band Material: Leather
		utils.clickFilter("Leather");

		// Brand: Titan
		utils.clickBrandFilter("Titan");

		// Discount: 25% Off or more
		utils.clickFilter("25% Off or more");

		// Price Range: 6000 - 8000
		String pricefilterUrl = driver.getCurrentUrl() + "&low-price=6000&high-price=8000";
		driver.navigate().to(pricefilterUrl);
		Thread.sleep(5000);
		
		// 4. Fetch first product details
		WebElement firstProduct = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("(//div[@data-component-type='s-search-result'])[1]")));

		String price = firstProduct.findElement(By.xpath(".//span[@class='a-price-whole']")).getText();

		String mrp = firstProduct
				.findElement(By.xpath("//span[text()=\"M.R.P: \"]//..//..//div//span//span[@aria-hidden=\"true\"]"))
				.getText();

		String discount = firstProduct.findElement(By.xpath(".//span[contains(text(),'%')]")).getText();

		// 5. Print details
		System.out.println("First Selected Product Details:");
		System.out.println("Price: ₹" + price);
		System.out.println("MRP: " + mrp);
		System.out.println("Discount: " + discount);
		
	}
}
