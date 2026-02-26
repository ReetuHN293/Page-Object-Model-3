package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ApproveAssetRequestPage extends HomePageForUser{

	public ApproveAssetRequestPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy (xpath= "//table[@class='p-datatable-table']/tbody")
	private WebElement dashboard1;
	
	@FindBy (xpath = "button[@icon='icon-tick']")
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
	
		
	
	 
		public void approveISR(String ISRid)
		{
			WebElement dashboard1= driver.findElement(By.xpath("//div[normalize-space()='Asset Approval Requests']//following::div[contains(@id,'pr_id')]//tbody"));
		    List<WebElement> rows = dashboard1.findElements(By.tagName("tr"));
		    
		  //div[normalize-space()='Asset Transfer']//following::div[contains(@id,'pr_id')]//tbody//tr//div[text()=' STR -2283 ']
			for (int i = 0; i < rows.size(); i++) 
			{
				WebElement ele = driver.findElement(
						By.xpath("//div[normalize-space()='Asset Approval Requests']//following::div[contains(@id,'pr_id')]//tbody/tr//div[text()=' "+ISRid+" ']"));
				// List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
				if (ele.getText().equals(ISRid))     
				{
					//System.out.println(ele.getText());
					
					
					WebElement ele2 =driver.findElement(By.xpath("//div[normalize-space()='Asset Approval Requests']//following::div[contains(@id,'pr_id')]//tbody/tr//div[text()=' "+ISRid+" ']//following::div//button[@icon='icon-tick']"));
					
					if (ele2.isDisplayed()) 
					{
						ele2.click();
			
						JavascriptExecutor js = (JavascriptExecutor) driver;
					//	js.executeScript("arguments[0].click();", approvalBtn);
						//approvalBtn.click();
						
//						driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
	//
//				        try {
//						//waitForVisibalityOfElement(driver, selectActionBtn);
//						//waitForElementtobeClickable(driver, selectActionBtn);
//				        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//						js.executeScript("arguments[0].click();", selectActionBtn);
//						selectActionBtn.click();
//				        }
//				        catch(Exception e)
				        
				        	js.executeScript("arguments[0].click();", selectActionBtn);
							selectActionBtn.click();
				        
						
						
					
//					waitForVisibalityOfElement(driver, selectActionBtn);
//					waitForElementtobeClickable(driver, selectActionBtn);
//					selectActionBtn.click();
					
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
		}


