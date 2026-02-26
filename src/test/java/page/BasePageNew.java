package page;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

public class BasePageNew 
{
	private static final By By = null;
	public WebDriver driver;
	public Actions act;
	public static long pageLoadTimeout = 70;
	public static long implicitWait = 10;
	
    public BasePageNew(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
        this.driver= driver;
        act = new Actions(this.driver);
    }

    @FindBy(xpath="//input[@placeholder='Username']")
    private WebElement unTB;

    @FindBy(xpath="//input[@placeholder='Password']")
    private WebElement pwTB;

    @FindBy(xpath="//span[@class='p-button-label']")
    private WebElement loginBTN;

    @FindBy(xpath="//span[contains(text(),'invalid')]")
    private WebElement errMsg;
    
    @FindBy(xpath ="//button[@label='Add']")
    private WebElement addBtn;
    
    @FindBy(xpath = "//button[contains(@class,'p-datepicker-year p-link')]")
    private WebElement yearBtn;

    @FindBy(xpath = "//button[contains(@class,'next p-link')]")
    private WebElement nextBtn;
    
    @FindBy (xpath = "//button[contains(@class,'p-datepicker-month p-link')]")
    private WebElement monthBtn;
    
    @FindBy (xpath = "//table[contains(@class,'p-datepicker-calendar')]")
    private WebElement calenderTable;
    
    @FindBy (xpath="//button//span[text()='Submit']")
    private WebElement submitBtn;

    @FindBy (xpath = "//button//span[text()='SUBMIT']")
    private WebElement submitBtnforApprover;

    @FindBy (xpath = "//p-avatar[@class='p-element ng-star-inserted']")
    private WebElement userIcon;

    @FindBy (xpath = "//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='\"+option+\"']")
	private WebElement selectOption;
    
    @FindBy (xpath = "//span[contains(text(),'Logout')]")
    private WebElement logoutBtn;
    
    @FindBy (xpath="//button[contains(@class, 'p-button-icon-only') and contains(@icon, 'pi pi-arrow-right')]//span[@class='p-ink']")
	private WebElement arrowBtn;
    
    @FindBy (xpath = "//p-calendar/following::input[@placeholder='Required By']")
    private WebElement calender;
    
    @FindBy (xpath = "//p-toastitem//div[contains(@class, 'p-toast-summary')]")
    private WebElement message;
    
    @FindBy(xpath = "//div[@id='container']//button[@icon='pi pi-arrow-left']")
	private WebElement backBtn;
    
    @FindBy (xpath = "//button[@label='OK']")
    private WebElement OKbtn;


    public void setUserName(String un)
    {
        unTB.sendKeys(un);
    }

    public void setPassword(String pw)
    {
        pwTB.sendKeys(pw);
    }

    public void clickLoginButton()
    {
        loginBTN.click();
    }

    public boolean verifyErrMsgDisplayed(WebDriverWait wait)
    {
        try
        {
            wait.until(ExpectedConditions.visibilityOf(errMsg));
            Reporter.log("Err Msg is displayed",true);
            return true;
        }
        catch (Exception e)
        {
            Reporter.log("Err Msg is NOT displayed",true);
            return false;
        }
    }

    public boolean verifyLoginPageIsDisplayed(WebDriverWait wait)
    {
        try
        {
            wait.until(ExpectedConditions.visibilityOf(loginBTN));
            Reporter.log("Login page is displayed",true);
            return true;
        }
        catch (Exception e)
        {
            Reporter.log("Login page is NOT displayed",true);
            return false;
        }
    }
    
    public void clickArrowBtn()
   	{
       	JavascriptExecutor js = (JavascriptExecutor) driver;
       	js.executeScript("arguments[0].click();", arrowBtn);
//       	try
//       	{
//   		waitForVisibalityOfElement(driver, arrowBtn);
//   		waitForElementtobeClickable(driver, arrowBtn);
//   		//act.moveToElement(arrowBtn).click().perform();
//   		arrowBtn.click();
//       	}
//       	catch (Exception e)
//       	{
//       		
//       		js.executeScript("arguments[0].click();", arrowBtn);
//   			
//       	}
   	}
    
    public void login(String userName, String passWord)

    {
    	
    	setUserName(userName);
    	setPassword(passWord);
    	clickLoginButton();
    }
    
    public void logout ()

    {
    	waitForVisibalityOfElement(driver, userIcon);
    	try 
    	{
         act.moveToElement(userIcon).click().perform();
         logoutBtn.click();
    	}
    	catch (Exception e)

    	{
    		act.moveToElement(userIcon).click().perform();	
    		logoutBtn.click();
    	}
    	
    }
    
    public void clickAdd()
    {
    	waitForElementtobeClickable(driver, addBtn);
    	addBtn.click();
    }
    
    public void waitForVisibalityOfElement(WebDriver driver,WebElement elm)
    {
        new WebDriverWait(driver,Duration.ofSeconds(60)).until(ExpectedConditions.visibilityOf(elm));
    }
    
    public void waitForElementtobeClickable(WebDriver driver,WebElement elm)
    {
        new WebDriverWait(driver,Duration.ofSeconds(60)).until(ExpectedConditions.elementToBeClickable(elm));
    }
    
    public void sleep(){
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }
    }
     
    public void selectDate(String date)
    {
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        int totalMonthsDifference=0;
		try {

			Date currentDate = sdf.parse(LocalDate.now().toString());
			System.out.println(currentDate+"= current date");
			Date targetDate = sdf.parse(date);
			System.out.println(targetDate+"= target date");

			Calendar currentCal = Calendar.getInstance();
			currentCal.setTime(currentDate);

			Calendar targetCal = Calendar.getInstance();
			targetCal.setTime(targetDate);

			int yearDifference = targetCal.get(Calendar.YEAR) - currentCal.get(Calendar.YEAR);
			int monthDifference = targetCal.get(Calendar.MONTH) - currentCal.get(Calendar.MONTH);

			 totalMonthsDifference = yearDifference * 12 + monthDifference;

			System.out.println("Months difference: " + totalMonthsDifference);
		} catch (ParseException e) {
			e.printStackTrace();
		}
			
		WebElement calender = driver.findElement(org.openqa.selenium.By.xpath("//table[contains(@class,'p-datepicker-calendar')]"));
		
    	String[] temp= date.split("-");
		String dt= temp[2];      
		
		int i=0; 
		while(!(i==totalMonthsDifference))
		{       
			
			nextBtn.click();
			i+=1;
			sleep();
		}
		
        List<WebElement> rows = calender.findElements(org.openqa.selenium.By.tagName("tr"));  
        for(int j=1 ;j<rows.size();j++)
        {
        	List<WebElement> cols= rows.get(j).findElements(org.openqa.selenium.By.tagName("td"));
        	for (WebElement ele: cols)
        	{
        		
        		if(ele.getText().equals(dt)&&ele.isEnabled())
        		{
        			ele.click();
        			break;
        		}
        	}
        }
	}
    
    public void clickSubmit() throws InterruptedException
    {
    	
    	driver.findElement(By.tagName("body")).click();
    	//WebElement ele = driver.findElement(By.xpath("//div[@class='form-footer ng-star-inserted']"));
    	   // driver.switchTo().frame(ele);
    	    if(submitBtn.isDisplayed()) {
    	    	Thread.sleep(2000);
    	    submitBtn.click();
    	    }
    	   // WebElement ele = driver.findElement(By.xpath("//button//span[text()='Preview']"));
    	   
    }
    
    public void clickSubmitforApprover()
    {
    	try {
    	waitForElementtobeClickable(driver, submitBtnforApprover);
    	submitBtnforApprover.click();
    	}
    	catch (Exception e)
    	{
    		submitBtnforApprover.click();
    	}
    }
    
    public void selectOption(String option)
	{
		selectOption(option);
		
	}
    
    public void requiredByforPR(String date)
	{
    	
		try
		{
			calender.click();
			
		}
		
		catch(Exception e)
		{
			calender.click();
		}
		
		 String[] temp= date.split("-");
		 
		String year = temp[0];
		String month= temp[1];   
		String dt= temp[2];      
		
		WebElement nextBtn = driver.findElement(org.openqa.selenium.By.xpath("//div[contains(@class,'p-datepicker-title')]/following::button//span[contains(@class,'p-datepicker-next-icon')]"));
		
		WebElement calyear =driver.findElement(org.openqa.selenium.By.xpath("//div[contains(@class,'p-datepicker-title')]//button[contains(@class,'p-datepicker-year')]"));
		waitForVisibalityOfElement(driver, calyear);
		waitForElementtobeClickable(driver, nextBtn);
		
		String getYear = calyear.getText();
		
		while(!getYear.equals(year))
		{                                
			nextBtn.click();
			getYear = calyear.getText();
			waitForVisibalityOfElement(driver, calyear);
		}
		
		WebElement calmonth= driver.findElement(org.openqa.selenium.By.xpath("//div[contains(@class,'p-datepicker-title')]//button[contains(@class,'p-datepicker-month')]"));
		waitForVisibalityOfElement(driver, calmonth);
		waitForElementtobeClickable(driver, nextBtn);
		
		String getMonth = calmonth.getText();
		
		while(!getMonth.equals(month))
		{     
			nextBtn.click();
			getMonth = calmonth.getText();
			waitForVisibalityOfElement(driver, calmonth);
		}
		WebElement calender= driver.findElement(org.openqa.selenium.By.xpath("//table[contains(@class,'p-datepicker-calendar')]"));
        List<WebElement> rows = calender.findElements(org.openqa.selenium.By.tagName("tr"));    
        for(int i=1 ;i<rows.size();i++)
        {
        	List<WebElement> cols= rows.get(i).findElements(org.openqa.selenium.By.tagName("td"));
        	for (WebElement ele: cols)
        	{
        		if(ele.getText().equals(dt))
        		{
        			ele.click();
        			break;
        		}
        	}
        }
    
	}
    
    public void validateSubmission()
    {
    	String actualMessage = message.getText();
        System.out.println("Captured Toast Message: " + actualMessage);
        
     try {
              
         if (actualMessage.contains("Success")) 
         {
             System.out.println("✅ Test Passed: Toast message indicates success.");
             Assert.assertTrue(true, "Toast message indicates success.");
             Reporter.log("✅ Validation Passed: Data submission is " + actualMessage, true);  
         }
         
//         else if (actualMessage.contains("failed")) 
//         {
//             System.out.println("Test Failed: Toast message indicates failure.");
//             Assert.fail("Toast message indicates failure.");
//             Reporter.log("Validation Failed: " + actualMessage, true);
//         } 
         
             else
             {
        
             Assert.fail("❌ Validation Failed: " + actualMessage + " while submitting data ");
             Reporter.log("❌ Validation Failed: " + actualMessage + " while submitting data ");
         }

     } catch (Exception e) {

         Assert.fail("Exception occurred while capturing toast message.");
         Reporter.log("Exception occurred while capturing toast message");
    	
     }
 }
         
    
    
	public void waitForPageToLoad(WebDriver driver, int timeoutInSeconds) {
		new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
				.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
						.equals("complete"));
		
	}
	
	
	public void clickBackBtn()
	{
		try {
		waitForElementtobeClickable(driver, backBtn);
		backBtn.click();
		}
		catch (Exception e)
		{
			waitForElementtobeClickable(driver, backBtn);
			backBtn.click();
		}
	}
	
	public void clickOK()
	{
		OKbtn.click();
	}
	
	
	public void dropdown(WebElement list, String expectedText) {
	    try {
	        List<WebElement> options = list.findElements(By.xpath("//p-dropdown[contains(@class,'p-dropdown-items-wrapper')]//following::li[@aria-label='"+expectedText+"']"));

	        boolean found = false;
	        for (WebElement option : options) {
	            if (option.getText().trim().equalsIgnoreCase(expectedText)) {
	            	option.click();
	                found = true;
	                break;
	            }
	        }
	        

	        
	        if (!found) {
	            String msg = "❌ Text '" + expectedText + "' not found in dropdown.";
	            Reporter.log(msg, true);
	            System.out.println(msg);
	            Assert.fail(msg);
	        } 

	}
	    
	        
//	    } catch (NoSuchElementException e) {
//	        String msg = "❌ Text '" + expectedText + "' not found: " + e.getMessage();
//	        Reporter.log(msg, true);
//	        System.out.println(msg);
//	        Assert.fail(msg);
//	    } 


catch (Exception e) {
	        String msg = "❌ Error while checking dropdown '" + expectedText + "': " + e.getMessage();
	        Reporter.log(msg, true);
	        System.out.println(msg);
	        Assert.fail(msg);
	    }
	}

	 
	 public void verifyElement(WebElement element, String elementName, String pageName) {
		    try {
		        if (element != null && element.isDisplayed()) {
		            String msg = "✅ Element '" + elementName + "' is present on " + pageName;
		            //Reporter.log(msg, true);
		            System.out.println(msg);
		        } else {
		            String msg = "❌ Element '" + elementName + "' is NOT visible on " + pageName;
		            Reporter.log(msg, true);
		            System.out.println(msg);
		            Assert.fail(msg);
		        }
		    } 
//		    catch (NoSuchElementException e) {
//		        String msg = "❌ Element '" + elementName + "' is NOT present on " + pageName;
//		        Reporter.log(msg, true);
//		        System.out.println(msg);
//		        Assert.fail(msg);
//	    } 
		        catch (Exception e) {
		        String msg = "❌ Element '" + elementName + "' on " + pageName + ": " +e.getMessage();
		        Reporter.log("❌ Element '" + elementName +"' is NOT present on " +pageName, true);
		        System.out.println(msg);
		        Assert.fail(msg);
		    }
		}



}

