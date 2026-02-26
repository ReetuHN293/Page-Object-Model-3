package page;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageForManager extends HomePageForUser {

	public HomePageForManager(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
  
	
	
	@FindBy (xpath = "//span[contains(text(),'Requests')]")
	private WebElement requestsBtn;
	
	@FindBy (xpath = "//button//following::span[contains(text(),'Inward/Outward')]")
	private WebElement IOBtn;
	
	@FindBy(xpath = "//div[contains(text(),'Purchase Request')]//following::button[@type='button'][1]")
	private WebElement purchaseRequestBtn;
	
	@FindBy(xpath = "//div[contains(text(),'Purchase Request')]//following::a//span[contains(text(),'Add Data')]")
	private WebElement purchaseRequestAddBtn;
	
	@FindBy(xpath = "//div[contains(text(),'Purchase Request')]//following::a//span[contains(text(),'View Data')]")
	private WebElement purchaseRequestViewBtn;
	
	@FindBy(xpath = "//div[contains(text(),'Stock Transfer Request ')]//following::button[@type='button']")
	private WebElement transferRequestBtn;
	
	@FindBy(xpath= "//div[contains(text(),'Receipt')]/..//button")
	private WebElement receipt;
	
	@FindBy(xpath ="//div[contains(text(),'Issuance')]/..//button")
	private WebElement issuance;
	
	
	   JavascriptExecutor js = (JavascriptExecutor) driver;
	
	public void clickRequestBtn()
	{
		waitForVisibalityOfElement(driver, requestsBtn);
		waitForElementtobeClickable(driver, requestsBtn);
		requestsBtn.click();
	}
	
	public void clickIObtn()
	{
	
		try {
			waitForVisibalityOfElement(driver,IOBtn);
		waitForElementtobeClickable(driver, IOBtn);
		IOBtn.click();
		}
		catch(Exception e)
		{
			
			waitForVisibalityOfElement(driver,IOBtn);
				waitForElementtobeClickable(driver, IOBtn);
				IOBtn.click();
			
		}
	}
	
	public void navigatePurchaserequest()
	{
		sleep();
		waitForPageToLoad(driver, 15);
		js.executeScript("arguments[0].click();", purchaseRequestBtn);
//		sleep();
//		try 
//		{
//			waitForPageToLoad(driver, 15);
//			waitForVisibalityOfElement(driver, purchaseRequestBtn);
//			waitForElementtobeClickable(driver, purchaseRequestBtn);
//			purchaseRequestBtn.click();
//		} 
//		catch (Exception e) 
//		{
//			waitForPageToLoad(driver, 15);
//			waitForVisibalityOfElement(driver, purchaseRequestBtn);
//			waitForElementtobeClickable(driver, purchaseRequestBtn);
//			purchaseRequestBtn.click();
//		}
	}
	
	public void clickPurchaseRequestAdd()
	{
		sleep();
		waitForPageToLoad(driver, 15);
		try
		{
		waitForVisibalityOfElement(driver, purchaseRequestBtn);
		waitForElementtobeClickable(driver, purchaseRequestBtn);
		purchaseRequestAddBtn.click();
		}
		catch (Exception e)
		{
			waitForPageToLoad(driver, 15);
			waitForVisibalityOfElement(driver, purchaseRequestBtn);
			waitForElementtobeClickable(driver, purchaseRequestBtn);
			purchaseRequestAddBtn.click();
		}
	}
	
	public void clickPurchaseRequestView()
	{
		try {
		waitForVisibalityOfElement(driver, purchaseRequestBtn);
		waitForElementtobeClickable(driver, purchaseRequestBtn);
		purchaseRequestViewBtn.click();	
		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, purchaseRequestBtn);
			waitForElementtobeClickable(driver, purchaseRequestBtn);
			purchaseRequestViewBtn.click();	
		}
	}
	 
	public void navigateTranferRequest()
	{
		try {
		sleep();
		waitForVisibalityOfElement(driver, transferRequestBtn);
		waitForElementtobeClickable(driver, transferRequestBtn);
		transferRequestBtn.click();
		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, transferRequestBtn);
			waitForElementtobeClickable(driver, transferRequestBtn);
			transferRequestBtn.click();
		}
	}
	
	public void navigateReceipt()
	{
		try {
		sleep();
		waitForElementtobeClickable(driver, receipt);
		receipt.click();
		}
		catch(Exception e)
		{
			sleep();
			waitForElementtobeClickable(driver, receipt);
			receipt.click();
		}
	}
	
	public void navigateIssuance()
	{
		try {
		sleep();
		waitForElementtobeClickable(driver, issuance);
		issuance.click();
		}
		catch(Exception e)
		{
			sleep();
			waitForElementtobeClickable(driver, issuance);
			issuance.click();
		}
	}
	
	
	
}
