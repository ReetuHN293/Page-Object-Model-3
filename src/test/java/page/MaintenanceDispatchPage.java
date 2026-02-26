package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MaintenanceDispatchPage extends HomePageForServiceCenter {

	public MaintenanceDispatchPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//p-dropdown/..//div/..//span[contains(text(),'Maintenance Request Receipt')]")
	private WebElement maintenanceReceipt;
	
	@FindBy (id = "48280")
	private WebElement uploadImage;
	
	@FindBy (xpath = "//button[@label='Take a Photo']")
	private WebElement takePhoto;
	
	@FindBy (xpath = "//button[@label='CAPTURE']")
	private WebElement capture;
	
	@FindBy (xpath = "//div[contains(@class,'p-dropdown-items-wrapper')]")
	private WebElement list;
	
	public void receiptNumber(String number)
	{
		maintenanceReceipt.click();
		waitForElementtobeClickable(driver, list);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+number+"']")).click();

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
