package page;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageForUser extends BasePageNew {

	public HomePageForUser(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath="//div[contains(text(),'Asset Request')]//following::button[@type='button'][1]")
	private WebElement assetRequestBtn;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Request')]//following::button[@type='button'][2]")
	private WebElement maintenanceRequestBtn;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Request')]//following::button[@type='button'][3]")
	private WebElement ackReceiptBtn;
	
	@FindBy (xpath = "//span[contains(text(),'My Assets')]")
	private WebElement myAssets;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Request')]//following::a//span[contains(text(),'Add Data')]")
	private WebElement assetRequestAdd;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Request')]//following::a//span[contains(text(),'View Data')]")
	private WebElement assetRequestView;
	
	JavascriptExecutor js = (JavascriptExecutor)driver;
	 
	public void navigateMyAssets()
	{
		sleep();
		waitForElementtobeClickable(driver, myAssets);
		//js.executeScript("arguments[0].click();", myAssets);
		myAssets.click();
	}
	
	public void navigateAssetRequestBtn()
	{
		try {
		sleep();
		waitForElementtobeClickable(driver, assetRequestBtn);
		waitForVisibalityOfElement(driver, assetRequestBtn);
		assetRequestBtn.click();
		}
		
		catch(Exception e)
		{
			waitForElementtobeClickable(driver, assetRequestBtn);
			waitForVisibalityOfElement(driver, assetRequestBtn);
			assetRequestBtn.click();
		}
	}
	
	public void clickAssetRequestAdd()
	{
		try { 
			waitForElementtobeClickable(driver, assetRequestAdd);
			waitForVisibalityOfElement(driver, assetRequestAdd);
			assetRequestAdd.click();
		}
		catch (Exception e)
		{
			waitForElementtobeClickable(driver, assetRequestAdd);
			waitForVisibalityOfElement(driver, assetRequestAdd);
			assetRequestAdd.click();
		}
	}
	
	public void clickAssetRequestView()
	{
		try { 
			waitForElementtobeClickable(driver, assetRequestView);
			waitForVisibalityOfElement(driver, assetRequestView);
			assetRequestView.click();
		}
		catch (Exception e)
		{
			waitForElementtobeClickable(driver, assetRequestView);
			waitForVisibalityOfElement(driver, assetRequestView);
			assetRequestView.click();
		}
	}
	
	public void navigateMaintenanceRequestBtn()
	{
		
			//waitForVisibalityOfElement(driver, maintenanceRequestBtn);
		waitForElementtobeClickable(driver, maintenanceRequestBtn);
		js.executeScript("arguments[0].click();", maintenanceRequestBtn);
		
		
	}
	
	public void navigateAckReceiptBtn()
	{
		waitForElementtobeClickable(driver, ackReceiptBtn);
		js.executeScript("arguments[0].click();", ackReceiptBtn);
	}
	
}
