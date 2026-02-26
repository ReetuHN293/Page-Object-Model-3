package page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ApproveStockTransferPage extends StockTransferRequestPage{

	public ApproveStockTransferPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy (xpath= "//div[@class='p-tabview-nav-content']//li//span[normalize-space()='Asset Transfer Requests']")
	private WebElement assetTransferDashboard;

	@FindBy (xpath = "//table[@id='pr_id_3-table']/tbody/tr")
	private WebElement dashboard2;
	
	@FindBy (xpath = "//button[@icon='icon-tick']")
	private WebElement actionBtn;
	
	@FindBy (xpath = "//p-button[@label='Approvals']")
	private WebElement approvalBtn;
	
	@FindBy (xpath = "//div[contains(@class, 'workflowapprover-sidebar')]//p-dropdown")
	private WebElement selectActionBtn;
	
	@FindBy (xpath = "//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='APPROVED']")
	private WebElement approvedBtn;
	
	@FindBy (xpath = "//textarea[@placeholder='Comments']")
	private WebElement addComment;

	@FindBy (xpath = "//div[contains(@class,'p-sidebar-header')]//following::button[@type='button']")
	private WebElement clickOK;
	
//	@FindBy (xpath = "//p-dropdown[@id='47668']")
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Store')]")
	private WebElement store;
	
	public void approveSTR(String STRid)
	{
		
		waitForVisibalityOfElement(driver, assetTransferDashboard);
		waitForElementtobeClickable(driver, assetTransferDashboard);
		assetTransferDashboard.click();
		
		WebElement dashboard1= driver.findElement(By.xpath("//div[normalize-space()='Asset Transfer']//following::div[contains(@id,'pr_id')]//tbody"));
	    List<WebElement> rows = dashboard1.findElements(By.tagName("tr"));
	    
	  //div[normalize-space()='Asset Transfer']//following::div[contains(@id,'pr_id')]//tbody//tr//div[text()=' STR -2283 ']
		for (int i = 0; i < rows.size(); i++) 
		{
			WebElement ele = driver.findElement(
					By.xpath("//div[normalize-space()='Asset Transfer']//following::div[contains(@id,'pr_id')]//tbody/tr//div[text()=' " + STRid + " ']"));
			// List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			if (ele.getText().equals(STRid))     
			{
				System.out.println(ele.getText());
				
				
				WebElement ele2 =driver.findElement(By.xpath("//div[normalize-space()='Asset Transfer']//following::div[contains(@id,'pr_id')]//tbody/tr//div[text()=' " + STRid + " ']//following::div//button[@icon='icon-tick']"));
				
				
				
				if (ele2.isDisplayed()) 
				{
					ele2.click();
		
					JavascriptExecutor js = (JavascriptExecutor) driver;
					//js.executeScript("arguments[0].click();", approvalBtn);
				//	approvalBtn.click();
					
//					driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//
//			        try {
//					//waitForVisibalityOfElement(driver, selectActionBtn);
//					//waitForElementtobeClickable(driver, selectActionBtn);
//			        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//					js.executeScript("arguments[0].click();", selectActionBtn);
//					selectActionBtn.click();
//			        }
//			        catch(Exception e)
			        try {
				        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

			        	js.executeScript("arguments[0].click();", selectActionBtn);
						selectActionBtn.click();
			        }
			        catch(Exception e)
			        {
			        	js.executeScript("arguments[0].click();", selectActionBtn);
						selectActionBtn.click();
			        }
					
					
				
//				waitForVisibalityOfElement(driver, selectActionBtn);
//				waitForElementtobeClickable(driver, selectActionBtn);
//				selectActionBtn.click();
				
				waitForVisibalityOfElement(driver, approvedBtn);
				waitForElementtobeClickable(driver, approvedBtn);
				approvedBtn.click();
				
				waitForVisibalityOfElement(driver, addComment);
				waitForElementtobeClickable(driver, addComment);
				addComment.sendKeys("Approved Stock Transfer Request");
				
				waitForVisibalityOfElement(driver, clickOK);
				waitForElementtobeClickable(driver, clickOK);
				clickOK.click();
				break;
			}
		}
		}
		} 
	
	public void assignStore(String assigntostore)
	{
		try {
		waitForVisibalityOfElement(driver, store);
		store.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+assigntostore+"']")).click();
		}
		catch (Exception e)
		{
			store.click();
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+assigntostore+"']")).click();
			
		}
	}
	
	}

