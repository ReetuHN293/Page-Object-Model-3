package test;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


import page.ReceiptPageForManager;
import page.ApproveMaintenanceRequestPage;
import page.AssetRequestByUserPage;
import page.HomePageForServiceCenter;
import page.HomePageForStoreKeeperPage;
import page.StockTransferRequestPage;
import util.Excel;


public class TestPurchaseRequest extends BaseTestNew

{
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "PurchaseRequest")
	public void purchaseRequest(String manager, String password, String product, String quantity, String date,String approver, 
			 String keeper, String RFID, String serialNo, String aisle, String shelf, String admin) throws Throwable
	{
		
		basePageNew.login(manager, password);
		basePageNew.sleep();
	    homePageManager.navigatePurchaserequest();
	    homePageManager.clickPurchaseRequestAdd();
		String  PRid = purchaseRequestPage.getPRid();
		System.out.println(PRid);
		basePageNew.clickAdd();
		purchaseRequestPage.productName(product);
  	    purchaseRequestPage.requiredQuantity(quantity);
		purchaseRequestPage.requiredDate(date);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Purchase Request by Store Manager, request ID is " + PRid);
		basePageNew.validateSubmission();
		basePageNew.logout();
	
		basePageNew.login(approver, password);
		basePageNew.clickArrowBtn();
		approvePRPage.dashboard();
		approvePRPage.approvePR(PRid, "APPROVED", "Purhcase Request approved ");
		basePageNew.clickSubmitforApprover();
		Reporter.log("🎯 Purchase Request " + PRid + " is approved by Procurement");
		basePageNew.validateSubmission();
		basePageNew.logout();

		basePageNew.login(manager, password);
		homePageManager.clickArrowBtn();
		homePageManager.clickIObtn();
		homePageManager.navigateReceipt();
		String INnumber = receiptStoreManagerPage.getINnumber();
		System.out.println(INnumber);
		Reporter.log("🎯 The inward ID of "+ PRid + " is "+ INnumber);
		receiptStoreManagerPage.receiptType("Purchase Request");			
		receiptStoreManagerPage.chooseReceiptPRID(PRid);
		receiptStoreManagerPage.quantityReceived(quantity);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Receipt by Store manager");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(keeper, password);
		basePageNew.sleep();
		basePageNew.clickArrowBtn();
		homePageKeeper.navigateAssetOnboarding();
		homePageKeeper.addAssetOnboarding();
		assetOnboardingPage.selectPurchaseReceiptNo(INnumber);
		assetOnboardingPage.selectProduct(product);
		basePageNew.clickAdd();
		assetOnboardingPage.horizontalScroll();
		assetOnboardingPage.enterRFID(RFID);
		assetOnboardingPage.enterSerialNo(serialNo);
		assetOnboardingPage.enterAisle(aisle);
		assetOnboardingPage.enterShelf(shelf);
		Reporter.log("🎯 Asset Onboarding by Store Keeper");
		assetOnboardingPage.validateQuantity(quantity);
		basePageNew.clickSubmit();
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(admin, password);
		basePageNew.clickArrowBtn();
		administratorHomePage.navigateAssetHistory();
		searchAppPage.enterRFID(RFID);
		searchAppPage.searchAndDisplayRFID(RFID);
		basePageNew.logout();
		
		Reporter.log("🏁 Purchase Request Approval Flow is completed" );
	
        
	}
}
