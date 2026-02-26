package page;

import java.time.Duration;
import java.util.List;

import org.apache.poi.xdgf.usermodel.section.geometry.MoveTo;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ApprovePurchaseRequestPage extends PurchaseRequestPage{

	public ApprovePurchaseRequestPage(WebDriver driver) {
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
	
	@FindBy (xpath = "//span[contains(text(),'Dashboards')]")
	private WebElement clickDashboard;
	
	public void dashboard()
	{
		try {
			waitForVisibalityOfElement(driver, clickDashboard);
		    clickDashboard.click();
		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, clickDashboard);
			clickDashboard.click();
		}
	}
	public void approvePR(String PRid, String review, String comment ) throws Throwable
	
	{
		sleep();
		
		WebElement dashboard1= driver.findElement(By.xpath("//div[normalize-space()='Purchase Requests']//following::div[contains(@id,'pr_id')]//tbody"));
		waitForVisibalityOfElement(driver, dashboard1);
		waitForElementtobeClickable(driver, dashboard1);
	    List<WebElement> rows= dashboard1.findElements(By.tagName("tr"));
	    
	
		for (int i = 0; i < rows.size(); i++) 
		{
			WebElement ele = driver.findElement(
					By.xpath("//div[normalize-space()='Purchase Requests']//following::div[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+PRid+" ']"));
			// List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			if (ele.getText().equals(PRid))
			{
				System.out.println(ele.getText());
				WebElement ele2 = driver
						.findElement(By.xpath("//div[normalize-space()='Purchase Requests']//following::div[contains(@id,'pr_id')]//tbody/tr//div[text()=' "+PRid+" ']//following::div//button[@icon='icon-tick']"));
				if (ele2.isDisplayed()) 
				{
					ele2.click();		
					JavascriptExecutor js = (JavascriptExecutor) driver;
					//js.executeScript("arguments[0].click();", approvalBtn);
					//approvalBtn.click();
					//Thread.sleep(2000);
					//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

			        try {
					//waitForVisibalityOfElement(driver, selectActionBtn);
					//waitForElementtobeClickable(driver, selectActionBtn);
			        	
				        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

			       // driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
					//js.executeScript("arguments[0].click();", selectActionBtn);
			        	js.executeScript("arguments[0].click();", selectActionBtn);
			        	selectActionBtn.click();
			        }
			        catch(Exception e)
			        {
			        	js.executeScript("arguments[0].click();", selectActionBtn);
						selectActionBtn.click();
			        }
					
					waitForVisibalityOfElement(driver, approvedBtn);
					waitForElementtobeClickable(driver, approvedBtn);
					driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+review+"']")).click();
					//approvedBtn.click();
					
					waitForVisibalityOfElement(driver, addComment);
					waitForElementtobeClickable(driver, addComment);
					addComment.sendKeys(comment);
					
					waitForVisibalityOfElement(driver, clickOK);
					waitForElementtobeClickable(driver, clickOK);
					clickOK.click();
					break;
					

				}
			}
		}
		}
	
	

	
	
}
	

    
	
    

