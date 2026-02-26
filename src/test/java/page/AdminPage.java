package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePageNew
{
     public AdminPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//a//i[@class='icon-view_form']")
     private WebElement form;
     
	@FindBy (xpath = "//div[contains(@class,'input-search')]//following::input")
	private WebElement searchbox;
	
     public void clickFormMenu()
     { 
    	 waitForVisibalityOfElement(driver, form);
    	 form.click();
     }
     
     public void clickSearchBox()
     {
    	 waitForVisibalityOfElement(driver, searchbox);
    	 searchbox.sendKeys(null);
     }
     
}
