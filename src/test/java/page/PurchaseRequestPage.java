package page;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class PurchaseRequestPage extends BasePageNew {

	public PurchaseRequestPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}
  
	@FindBy(xpath= "//span[contains(text(),'PR')]")
	private WebElement PRid;
	
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Product')]")
	private WebElement product;
	
	@FindBy (xpath = "//div[contains(@class,'p-dropdown-items-wrapper')]")
	private WebElement list;
	
	@FindBy (xpath = "//input[@placeholder='Required Quantity']")
	private WebElement requiredQuantity;
	
	@FindBy (xpath = "//p-calendar//following::input[@placeholder='Required By']")
	private WebElement requiredBy;
	
	@FindBy (xpath = "//p-calendar//following::input[@placeholder='Required Date']")
	private WebElement requiredDate;
	
	@FindBy (xpath = "//button//span[contains(text(),'Submit')]")
	private WebElement submit;
	
	@FindBy (xpath = "//p-calendar[@id='47353']//button//span[contains(@class, 'icon-eventcalendar')]")
	private WebElement calBtn;
	
	JavascriptExecutor js =  (JavascriptExecutor)driver;
	
	public String getPRid()
	{
		return PRid.getText();
	}
	
	public void selectOption(String option)
	{
		selectOption(option);
	}
	
	public void productName(String productname) throws Throwable
	{
 
  //     WebElement ele = driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]//following::li[@aria-label='"+productname+"']"));

        Thread.sleep(4000);
        
		try {
			
	    waitForElementtobeClickable(driver, product);
		product.click();
		}
		catch(Exception e)
		{
			waitForElementtobeClickable(driver, product);
			product.click();
		
		}
		Thread.sleep(2000);
	       WebElement ele = driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]//following::li[@aria-label='"+productname+"']"));

		try {
		    waitForElementtobeClickable(driver, ele);
	        ele.click();
		}
		catch (Exception e)
		{
		    waitForElementtobeClickable(driver, ele);
	        ele.click();
		}
	}
	
	public void test(String date)
	{
		verifyElement(requiredDate, "Date Picker","Purchase Request Page");
		requiredDate.sendKeys(date);
	}

	public void requiredQuantity(String quantity)
	{
		verifyElement(requiredQuantity, "Input field","Purchase Request Page");
	   requiredQuantity.sendKeys(quantity);
	}
	
	public void requiredDate(String date)
	{
		verifyElement(requiredBy, "Input field: Required Date","Purchase Request Page");
		waitForElementtobeClickable(driver, requiredBy);
		JavascriptExecutor js =  (JavascriptExecutor) driver; 
		
		js.executeScript("arguments[0].click();", requiredBy);
		//requiredBy.click();
		sleep();
		
		selectDate(date);
		
	}
	
	public void enterDate(String date)
	{
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//	    double zoom = 80 / 100.0;
//
//	    js.executeScript("document.body.style.zoom = '" + zoom + "'");
		
//	    waitForVisibalityOfElement(driver, requiredBy);
//	    waitForElementtobeClickable(driver, requiredBy);
		
		Dimension screenSize = driver.manage().window().getSize();
		 int x = new Random().nextInt(screenSize.getWidth());
		    int y = new Random().nextInt(screenSize.getHeight());

//		    Actions actions = new Actions(driver);
//		    actions.moveByOffset(x, y).click().perform();

	    requiredBy.click();
	    sleep();
	    requiredQuantity.click();
		requiredBy.sendKeys(Keys.CONTROL + "a");
		requiredBy.sendKeys(Keys.BACK_SPACE);
		requiredBy.sendKeys(date);
	}
	
	public void submission()
	{
		JavascriptExecutor js =  (JavascriptExecutor) driver; 
			
		js.executeScript("arguments[0].click();", submit);
		submit.click();
	}
	
}
		
//		List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
//		System.out.println("Total iFrames on the page: " + iframes.size());

//		for (int i = 0; i < iframes.size(); i++) {
//		    WebElement iframe = iframes.get(i);
//		    driver.switchTo().frame(iframe);  // Switch to the current iFrame
//		    
//		    // Try interacting with the element inside the current iFrame
//		    try {
//		        WebElement button = driver.findElement(By.tagName("body"));
//		        button.click();  // Interact with the element if found
//		        break;  // Exit the loop once interaction is successful
//		    } catch (NoSuchElementException e) {
//		        System.out.println("Element not found inside iFrame " + i);
//		    }
		    
		    // Switch back to the main page if element is not found in this iFrame
		 //   driver.switchTo().defaultContent();
		//}
		
		