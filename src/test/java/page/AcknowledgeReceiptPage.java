package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AcknowledgeReceiptPage extends HomePageForUser {

	public AcknowledgeReceiptPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath ="//p-dropdown/..//div/..//span[text()='Transaction type']")
	private WebElement transactionType;
	
	@FindBy (xpath ="//p-dropdown[@id='48199']")
	private WebElement assetNumber;
	
	@FindBy (xpath = "//p-dropdown[@id='48185']")
	private WebElement maintenanceNumber;
	
	@FindBy (xpath = "//span//div[@id='48260']/div")
	private WebElement photo2;
	
	@FindBy  (xpath ="//span//div[@id='48259']/div")
	private WebElement photo1;
	
	@FindBy (xpath = "//span//button[@label='Take a Photo']")
	private WebElement takePhoto;
	
	@FindBy (xpath = "//button[@label='CAPTURE']")
	private WebElement capture;
	
	public void typeOfTransaction(String type)
	{
		transactionType.click();
		waitForVisibalityOfElement(driver, transactionType);
		waitForVisibalityOfElement(driver, transactionType);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+type+"']")).click();

	}
	
	public void assetRequestNo(String number)
	{
		assetNumber.click();
		waitForVisibalityOfElement(driver, assetNumber);
		waitForVisibalityOfElement(driver, assetNumber);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+number+"']")).click();

	
	}
	public void maintenanceRequestNo(String number)
	{
		maintenanceNumber.click();
		waitForVisibalityOfElement(driver, maintenanceNumber);
		waitForVisibalityOfElement(driver, maintenanceNumber);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+number+"']")).click();

	
	}
	
	
	
	public void uploadImage1()
	{
		try {
			sleep();
		waitForVisibalityOfElement(driver, photo1);
		waitForElementtobeClickable(driver, photo1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].click();", photo1);
		photo1.click();
		//waitForElementtobeClickable(driver, takePhoto);
		takePhoto.click();
		//waitForElementtobeClickable(driver, capture);
		capture.click();
		}
		
		catch(Exception e)
		{
			sleep();
			waitForVisibalityOfElement(driver, photo1);
			waitForElementtobeClickable(driver, photo1);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			//js.executeScript("arguments[0].click();", photo1);
			photo1.click();
			//waitForElementtobeClickable(driver, takePhoto);
			takePhoto.click();
			//waitForElementtobeClickable(driver, capture);
			capture.click();
		}
	}
		
	//
	public void uploadImage2()
	{ 
		try {
			sleep();
		waitForVisibalityOfElement(driver, photo2);
		waitForElementtobeClickable(driver, photo2);
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].click();", photo2);
		photo2.click();
		//waitForElementtobeClickable(driver, takePhoto);
		takePhoto.click();
		//waitForElementtobeClickable(driver, capture);
		capture.click();
        }
        
		catch(Exception e)
		{
			sleep();
			waitForVisibalityOfElement(driver, photo2);
			waitForElementtobeClickable(driver, photo2);
			//JavascriptExecutor js = (JavascriptExecutor) driver;
			//js.executeScript("arguments[0].click();", photo2);
			photo2.click();
			//waitForElementtobeClickable(driver, takePhoto);
			takePhoto.click();
			//waitForElementtobeClickable(driver, capture);
			capture.click();
		}
	}
}

