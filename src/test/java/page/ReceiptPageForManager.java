package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.Reporter;

public class ReceiptPageForManager extends HomePageForManager {

	public ReceiptPageForManager(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	@FindBy (xpath = "//p-dropdown/..//div/..//span[contains(text(),'Type of Receipt')]")
	private WebElement typeOfReceipt;
	
	@FindBy (xpath = "//p-dropdown[@id='47483']")
	private WebElement receiptSTRid;
	
//	@FindBy (xpath = "//p-dropdown[@id='47390']")
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Request ID')]")
	private WebElement receiptPRid;
	
	@FindBy (xpath = "//span[contains(text(),'IN')]")
	private WebElement inwardNumber;
	
	@FindBy (xpath = "//input[@placeholder='Received Quantity']")
	private WebElement receivedQuantity;
	
	@FindBy (xpath = "//div//span[contains(text(),'IN')]")
	private WebElement hiddenElement;
	
	
	public void receiptType(String type)
	{
		typeOfReceipt.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+type+"']")).click();

	}
	
	public void chooseReceiptSTRID(String STRid)
	{
		receiptSTRid.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+STRid+"']")).click();

	}
	
	public void chooseReceiptPRID(String PRid)
	{
		
		receiptPRid.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+PRid+"']")).click();

	}
	
	
	public void quantityReceived(String quantity)
	{
		
		     sleep();
			 JavascriptExecutor js =  (JavascriptExecutor) driver; 
			 receivedQuantity.sendKeys(quantity);
	}
	
	public String getINnumber()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String text = (String) js.executeScript("return arguments[0].textContent;", hiddenElement);
		System.out.println("Hidden text: " + text);
		return text;
	}
	
	public void checkPRidExists(String PRid)
	{
		receiptPRid.click();
		List <WebElement> options = driver.findElements(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+PRid+"']"));
		boolean found = false;

	    for (WebElement option : options) {
	        if (option.getText().trim().equalsIgnoreCase(PRid)) {
	            found = true;
	            option.click(); 
	            Reporter.log("✅ PR ID found and selected: " + PRid, true);
	            break;
	        }
	    }

	    if (!found) {
	    	String errorMessage = "❌ PR ID does not exist in dropdown: " + PRid + " PR ID could be rejected or receipt is not been issued by designated Store Manager";
	        Reporter.log(errorMessage, true);
	        Assert.fail(errorMessage);
	    }
	}
	
	
	}

