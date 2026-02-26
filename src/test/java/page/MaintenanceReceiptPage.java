package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MaintenanceReceiptPage extends HomePageForServiceCenter {

	public MaintenanceReceiptPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//p-dropdown[@id='48140']")
	private WebElement requestNo;
	
	@FindBy (xpath = "//span[contains(text(),'Href')]")
	private WebElement Href;
	
	public String getHref()
	{
		return Href.getText();
	}
	
	public void maintenanceRequestNo(String number) throws Throwable
	{
		requestNo.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+number+"']")).click();
        Thread.sleep(2000);
	}
}
