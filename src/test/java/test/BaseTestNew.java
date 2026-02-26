package test;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.AbstractDriverOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import page.AcknowledgeReceiptPage;
import page.ApproveAssetRequestPage;
import page.ApproveMaintenanceRequestPage;
import page.ApprovePurchaseRequestPage;
import page.ApproveStockTransferPage;
import page.AssetDispatchForKeeperPage;
import page.AssetOnboardingPage;
import page.AssetReceiptForKeeper;
import page.AssetRequestByUserPage;
import page.BasePageNew;
import page.HomePageForAdministrator;
import page.HomePageForManager;
import page.HomePageForServiceCenter;
import page.HomePageForStoreKeeperPage;
import page.HomePageForUser;
import page.IssuancePageForStoreManager;
import page.MaintenanceDispatchPage;
import page.MaintenanceReceiptPage;
import page.MaintenanceRequestPage;
import page.PurchaseRequestPage;
import page.ReceiptPageForManager;
import page.SearchAppPage;
import page.StockTransferRequestPage;
import page.ViewDataPage;
import util.Excel;

public class BaseTestNew {
	public final String d_grid="no";
	public final String d_gridurl="http://localhost:4444";	
	public final String d_browser="chrome";
	public final String d_appurl="https://sandbox.appsteer.io/#/login";	
	public final String d_ito="10";
	public final String d_eto="10";
	public final String xl_path="src/test/resources/InventoryTestData.xlsx";
	public final String sheet_name1 = "PurchaseRequest";
	public final String sheet_name2 = "StockTransferRequest";
	public final String sheet_name3 = "AssetRequest";
	public final String sheet_name4 = "MaintenanceRequest";
	public final String sheet_name5 = "ReceiptByDesignatedManager";
	public final String sheet_name6 = "DispatchByDesignatedKeeper";
	public final String sheet_name7 = "PurchaseRequestTest";
	
	public static WebDriver driver;
	public WebDriverWait wait;
	
	BasePageNew basePageNew;
	HomePageForUser homePageUser; //class object
	AssetRequestByUserPage assetRequestByUserPage;
	HomePageForManager homePageManager;
	PurchaseRequestPage purchaseRequestPage;
	ApprovePurchaseRequestPage approvePRPage;
	ReceiptPageForManager receiptStoreManagerPage;
	AssetOnboardingPage assetOnboardingPage;
	HomePageForStoreKeeperPage homePageKeeper;
	StockTransferRequestPage stockTransferPage;
	ApproveStockTransferPage approveSTRPage;
	IssuancePageForStoreManager issuanceStoreManagerPage;   
	AssetDispatchForKeeperPage assetDispatchKeeperPage;
	AssetReceiptForKeeper assetReceiptKeeperPage;
	ApproveMaintenanceRequestPage approveMaintenanceRequestPage;
	ApproveAssetRequestPage approveAssetRequestPage;
	MaintenanceRequestPage maintenanceRequestPage;
	HomePageForServiceCenter homePageServiceCenter;
	MaintenanceReceiptPage maintenanceReceiptPage;
	MaintenanceDispatchPage maintenanceDisptachPage;
	AcknowledgeReceiptPage acknowledgeReceiptPage;
	ViewDataPage viewDataPage;
	SearchAppPage searchAppPage;
	HomePageForAdministrator administratorHomePage;
	
	@Parameters({"grid","gridurl","browser","appurl","ito","eto"})
	@BeforeMethod
	public void preCondition(
			@Optional(d_grid) String grid,
			@Optional(d_gridurl) String gridurl,
			@Optional(d_browser) String browser,
			@Optional(d_appurl) String appurl,
			@Optional(d_ito) String ito,
			@Optional(d_eto) String eto) throws Exception
	{
		if(grid.equalsIgnoreCase("yes")) {
			URL url = new URL(gridurl);
			AbstractDriverOptions browserOptions;
			if(browser.equalsIgnoreCase("chrome"))
			{
				
				browserOptions = new ChromeOptions();
				
			}
			else if(browser.equalsIgnoreCase("firefox"))
			{
				
				browserOptions = new FirefoxOptions();
			}
			else
			{

				browserOptions = new EdgeOptions();
			}
			driver=new RemoteWebDriver(url, browserOptions);
			
			
		}else
		{
			
			if(browser.equalsIgnoreCase("chrome"))
			{
				driver=new ChromeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox"))
			{
				driver=new FirefoxDriver();
			}
			else
			{
				driver=new EdgeDriver();
			}
		}
		driver.get(appurl);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ito)));
		wait=new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(eto)));
		basePageNew= new BasePageNew(driver);
		
		homePageUser = new HomePageForUser(driver); //object reference
		assetRequestByUserPage = new AssetRequestByUserPage(driver);
		homePageManager = new HomePageForManager(driver);
		purchaseRequestPage = new PurchaseRequestPage(driver);
		approvePRPage = new ApprovePurchaseRequestPage(driver);
		receiptStoreManagerPage = new ReceiptPageForManager(driver);
		assetOnboardingPage = new AssetOnboardingPage(driver);
		homePageKeeper = new HomePageForStoreKeeperPage(driver);
		stockTransferPage = new StockTransferRequestPage(driver);
		approveSTRPage = new ApproveStockTransferPage(driver);
		issuanceStoreManagerPage = new IssuancePageForStoreManager(driver);
		assetDispatchKeeperPage = new AssetDispatchForKeeperPage(driver);
		assetReceiptKeeperPage = new AssetReceiptForKeeper(driver);
		approveMaintenanceRequestPage = new ApproveMaintenanceRequestPage(driver);
		approveAssetRequestPage = new ApproveAssetRequestPage(driver);
		maintenanceRequestPage = new MaintenanceRequestPage(driver);
		homePageServiceCenter = new HomePageForServiceCenter(driver);
		maintenanceReceiptPage = new MaintenanceReceiptPage(driver);
		maintenanceDisptachPage = new MaintenanceDispatchPage(driver);
		acknowledgeReceiptPage = new AcknowledgeReceiptPage(driver);
		viewDataPage = new ViewDataPage(driver);
		searchAppPage = new SearchAppPage(driver);
		administratorHomePage = new HomePageForAdministrator(driver);
	}
	
	@AfterMethod
	public void postCondition(ITestResult result) throws IOException
	{
//		String testName=result.getName();
//		int status = result.getStatus();
//		if(status==2)
//		{
//			TakesScreenshot t=(TakesScreenshot)driver;
//			File srcFile = t.getScreenshotAs(OutputType.FILE);
//			File dstFile=new File("./screenshot/"+testName+".png");
//			FileUtils.copyFile(srcFile, dstFile);
//			
//		}
//		driver.quit();
	}
	
	
	@DataProvider //not used
	public String[][] enterUsernameAndPwd(){
		int rowcount = Excel.getRowCount(xl_path,"Multilogin");
		int colcount=Excel.getColumnCount(xl_path, "Multilogin", rowcount);
		String[][] data= new String[rowcount+1][colcount];
		
		for (int i = 0; i <= rowcount; i++) {
			
			for (int j = 0; j < colcount; j++) {
				data[i][j]=Excel.getCellValue(xl_path, "Multilogin", i, j);
			}
		}
		Reporter.log(data.toString(),true);
		
		return data;
		
	}
	
	 @DataProvider (name ="PurchaseRequest")
	    public Object[][] PurchaseRequest()
	    {
		
		     int rowcount = Excel.getRowCount(xl_path, sheet_name1);
		     int colcount = Excel.getColumnCount(xl_path, sheet_name1, rowcount);

		     List<String[]> validData = new ArrayList<>();

		     for (int i = 1; i <= rowcount; i++) 
		     { 
		         boolean isEmptyRow = true;
		         String[] rowData = new String[colcount];

		         for (int j = 0; j < colcount; j++) {
		             String cellValue = Excel.getCellValue(xl_path, sheet_name1, i, j);
		             rowData[j] = cellValue;

		             if (cellValue != null && !cellValue.trim().isEmpty()) {
		                 isEmptyRow = false;
		             }
		         }

		         if (!isEmptyRow) {
		             validData.add(rowData);
		         }
		     }

		     for (int i = 0; i < validData.size(); i++) {
		         System.out.println("Row " + i + ": " + Arrays.toString(validData.get(i)));
		     }

		    
		     return validData.toArray(new Object[0][0]);
		 }
	 
	 @DataProvider (name ="StockTransferRequest")
	    public Object[][] StockTransferRequest()
	    {
		
		     int rowcount = Excel.getRowCount(xl_path, sheet_name2);
		     int colcount = Excel.getColumnCount(xl_path, sheet_name2, rowcount);

		     List<String[]> validData = new ArrayList<>();

		     for (int i = 1; i <= rowcount; i++) 
		     { 
		         boolean isEmptyRow = true;
		         String[] rowData = new String[colcount];

		         for (int j = 0; j < colcount; j++) {
		             String cellValue = Excel.getCellValue(xl_path, sheet_name2, i, j);
		             rowData[j] = cellValue;

		             if (cellValue != null && !cellValue.trim().isEmpty()) {
		                 isEmptyRow = false;
		             }
		         }

		         if (!isEmptyRow) {
		             validData.add(rowData);
		         }
		     }

		     for (int i = 0; i < validData.size(); i++) {
		         System.out.println("Row " + i + ": " + Arrays.toString(validData.get(i)));
		     }

		    
		     return validData.toArray(new Object[0][0]);
		 }
	
	 @DataProvider (name ="AssetRequest")
	    public Object[][] AssetRequest()
	    {
		
		     int rowcount = Excel.getRowCount(xl_path, sheet_name3);
		     int colcount = Excel.getColumnCount(xl_path, sheet_name3, rowcount);

		     List<String[]> validData = new ArrayList<>();

		     for (int i = 1; i <= rowcount; i++) 
		     { 
		         boolean isEmptyRow = true;
		         String[] rowData = new String[colcount];

		         for (int j = 0; j < colcount; j++) {
		             String cellValue = Excel.getCellValue(xl_path, sheet_name3, i, j);
		             rowData[j] = cellValue;

		             if (cellValue != null && !cellValue.trim().isEmpty()) {
		                 isEmptyRow = false;
		             }
		         }

		         if (!isEmptyRow) {
		             validData.add(rowData);
		         }
		     }

		     for (int i = 0; i < validData.size(); i++) {
		         System.out.println("Row " + i + ": " + Arrays.toString(validData.get(i)));
		     }

		    
		     return validData.toArray(new Object[0][0]);
		 }
	
	
	
	
	 @DataProvider (name ="MaintenanceRequest")
	    public Object[][] MaintenanceRequest()
	    {
		
		     int rowcount = Excel.getRowCount(xl_path, sheet_name4);
		     int colcount = Excel.getColumnCount(xl_path, sheet_name4, rowcount);

		     List<String[]> validData = new ArrayList<>();

		     for (int i = 1; i <= rowcount; i++) 
		     { 
		         boolean isEmptyRow = true;
		         String[] rowData = new String[colcount];

		         for (int j = 0; j < colcount; j++) {
		             String cellValue = Excel.getCellValue(xl_path, sheet_name4, i, j);
		             rowData[j] = cellValue;

		             if (cellValue != null && !cellValue.trim().isEmpty()) {
		                 isEmptyRow = false;
		             }
		         }

		         if (!isEmptyRow) {
		             validData.add(rowData);
		         }
		     }

		     for (int i = 0; i < validData.size(); i++) {
		         System.out.println("Row " + i + ": " + Arrays.toString(validData.get(i)));
		     }

		    
		     return validData.toArray(new Object[0][0]);
		 }


	 @DataProvider (name ="ReceiptByDesignatedManager")
	    public Object[][] receiptByDesignatedManager()
	    {
		
		     int rowcount = Excel.getRowCount(xl_path, sheet_name5);
		     int colcount = Excel.getColumnCount(xl_path, sheet_name5, rowcount);

		     List<String[]> validData = new ArrayList<>();

		     for (int i = 1; i <= rowcount; i++) 
		     { 
		         boolean isEmptyRow = true;
		         String[] rowData = new String[colcount];

		         for (int j = 0; j < colcount; j++) {
		             String cellValue = Excel.getCellValue(xl_path, sheet_name5, i, j);
		             rowData[j] = cellValue;

		             if (cellValue != null && !cellValue.trim().isEmpty()) {
		                 isEmptyRow = false;
		             }
		         }

		         if (!isEmptyRow) {
		             validData.add(rowData);
		         }
		     }

		     for (int i = 0; i < validData.size(); i++) {
		         System.out.println("Row " + i + ": " + Arrays.toString(validData.get(i)));
		     }

		    
		     return validData.toArray(new Object[0][0]);
		 }

	 @DataProvider (name ="DispatchByDesignatedKeeper")
	    public Object[][] dispatchByDesignatedKeeper()
	    {
		
		     int rowcount = Excel.getRowCount(xl_path, sheet_name6);
		     int colcount = Excel.getColumnCount(xl_path, sheet_name6, rowcount);

		     List<String[]> validData = new ArrayList<>();

		     for (int i = 1; i <= rowcount; i++) 
		     { 
		         boolean isEmptyRow = true;
		         String[] rowData = new String[colcount];

		         for (int j = 0; j < colcount; j++) {
		             String cellValue = Excel.getCellValue(xl_path, sheet_name6, i, j);
		             rowData[j] = cellValue;

		             if (cellValue != null && !cellValue.trim().isEmpty()) {
		                 isEmptyRow = false;
		             }
		         }

		         if (!isEmptyRow) {
		             validData.add(rowData);
		         }
		     }

		     for (int i = 0; i < validData.size(); i++) {
		         System.out.println("Row " + i + ": " + Arrays.toString(validData.get(i)));
		     }

		    
		     return validData.toArray(new Object[0][0]);
		 }


	
}
