package page;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageForServiceCenter extends HomePageForUser{

	public HomePageForServiceCenter(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//span[contains(text(),'Asset Maintenance')]")
	private WebElement assetMaintenance;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Maintenance Receipt')]/..//button")
	private WebElement clickReceipt;

	@FindBy (xpath = "//div[contains(text(),'Asset Maintenance Dispatch')]/..//button")
	private WebElement clickDispatch;
	
	public void navigateAssetReceipt()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", clickReceipt);
		//clickReceipt.click();
	}
	
	public void navigateAssetDispatch()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", clickDispatch);
		//clickDispatch.click();
	}
	
	public void clickAssetMaintenance()
	{
		assetMaintenance.click();
	}
}
