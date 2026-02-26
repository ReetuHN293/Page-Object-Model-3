package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class MaintenanceRequestPage extends HomePageForUser {

	public MaintenanceRequestPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//span[contains(text(),'SRQ')]")
	private WebElement SRQid;
	
	@FindBy(xpath = "//input[contains(@placeholder,'RFID')]")
	private WebElement enterRFID;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Serial No')]")
	private WebElement enterSerialNo;
	
	@FindBy (xpath = "//p-dropdown//span[contains(@class, 'p-dropdown-label') and contains(text(), 'Maintenance Type')]")
	private WebElement maintenanceType;
	
	@FindBy (xpath = "//input[contains(@placeholder,'Required By')]")
	private WebElement requiredDate;
	
	@FindBy (xpath = "//textarea[contains(@placeholder,'Asset Description')]")
	private WebElement description;
	
	@FindBy (id = "48276")
	private WebElement uploadImage;
	
	@FindBy (xpath = "//button[@label='Take a Photo']")
	private WebElement takePhoto;
	
	@FindBy (xpath = "//button[@label='CAPTURE']")
	private WebElement capture;
	
	@FindBy (xpath = "//div[contains(@class,'p-dropdown-items-wrapper')]")
	private WebElement list;
	
	@FindBy (xpath = "//span//input[@placeholder='UPC']")
	private WebElement upc;
	
	@FindBy (xpath = "//span//input[@placeholder='Product']")
	private WebElement product;
	
	
	public String getSRQid()
	{
		return SRQid.getText();
	}
	
	public String getUPC()
	{
		return upc.getText();
	}
	
	public String getProduct()
	{
		return product.getText();
	}
	
	public void enterRFID(String RFID)
	{
		enterRFID.sendKeys(RFID);
		
	}
	
	public void waitForSerialNo()
	{
		waitForVisibalityOfElement(driver, enterSerialNo);

	}
	
	public void pageScroll()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("arguments[0].scrollIntoView({inline: 'start', block: 'nearest'});", elementToScroll);
        js.executeScript("window.scrollBy(0, -500);");
	}
	
	public void typeOfMaintenance(String type)
	{
		try {
		waitForElementtobeClickable(driver, maintenanceType);
		maintenanceType.click();
		//waitForVisibalityOfElement(driver, list);
		waitForElementtobeClickable(driver, list);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+type+"']")).click();
		}
		catch (Exception e)
		{
			waitForElementtobeClickable(driver, maintenanceType);
			maintenanceType.click();
			//waitForVisibalityOfElement(driver, list);
			waitForElementtobeClickable(driver, list);
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+type+"']")).click();
			
		}
 
	}
	
	public void requiredBy(String date)
	{
			waitForElementtobeClickable(driver, requiredDate);
			requiredDate.click();
			sleep();
			
			selectDate(date);
		
	}
	
	public void assetDescription(String desc)
	{
		description.sendKeys(desc);
	}

	public void imageUpload()
	{
		waitForVisibalityOfElement(driver, uploadImage);
		waitForElementtobeClickable(driver, uploadImage);
		uploadImage.click();
		waitForElementtobeClickable(driver, takePhoto);
		takePhoto.click();
		waitForElementtobeClickable(driver, capture);
		capture.click();
	}
}
