package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageForStoreKeeperPage extends BasePageNew
{

	public HomePageForStoreKeeperPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath= "//a//span[contains(text(),'Asset Onboarding')]")
	private WebElement clickAssetOnboarding;
	
	@FindBy(xpath= "//span[contains(text(),'Asset Management')]")
	private WebElement clickAssetManagement;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Receipt')]/..//button")
	private WebElement clickAssetReceipt;
	
	@FindBy (xpath = "//div[contains(text(),'Asset Dispatch')]/..//button")
	private WebElement clickAssetDispatch;
	
	@FindBy(xpath = "//div[contains(text(),' Asset Onboarding ')]//following::button[@type='button']")
	private WebElement assetOnboardingAdd;
	
	
	public void navigateAssetOnboarding()
	{
		try {
		sleep();
		waitForElementtobeClickable(driver, clickAssetOnboarding);
		clickAssetOnboarding.click();
		}
		catch(Exception e) {
			sleep();
			waitForElementtobeClickable(driver, clickAssetOnboarding);
			clickAssetOnboarding.click();
		}
		
	}
	
	public void navigateAssetManagement()
	{
		try {
		waitForElementtobeClickable(driver, clickAssetManagement);
		clickAssetManagement.click();
		}
		catch(Exception e)
		{
			waitForElementtobeClickable(driver, clickAssetManagement);
			clickAssetManagement.click();
		}
	}
	
	public void navigateAssetReceipt()
	{
		try {
		waitForElementtobeClickable(driver, clickAssetReceipt);
		clickAssetReceipt.click();
		}
		catch(Exception e)
		{
			waitForElementtobeClickable(driver, clickAssetReceipt);
			clickAssetReceipt.click();
		}
	}
	
	public void navigateAssetDispacth()
	{
		try {
		waitForElementtobeClickable(driver, clickAssetDispatch);
		clickAssetDispatch.click();
		}
		catch(Exception e)
		{
			waitForElementtobeClickable(driver, clickAssetDispatch);
			clickAssetDispatch.click();
		}
	}
	
	public void addAssetOnboarding()
	{
		try {
			waitForVisibalityOfElement(driver, assetOnboardingAdd);
			assetOnboardingAdd.click();
			
		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, assetOnboardingAdd);
			assetOnboardingAdd.click();
		}
	}
}
