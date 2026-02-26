package test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class NegativeCases extends BaseTestNew
{

	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "PurchaseRequest")
	public void missingField(String manager, String password, String product, String quantity, String date,String approver,
			String receipt, String keeper,String onboard, String RFID, String serialNo, String aisle, String shelf) throws Throwable
	
	{
		basePageNew.login(manager,password);
		basePageNew.sleep();
	    homePageManager.navigatePurchaserequest();
	    homePageManager.clickPurchaseRequestAdd();
		String  PRid = purchaseRequestPage.getPRid();
		basePageNew.clickAdd();
		purchaseRequestPage.productName(product);
  	    purchaseRequestPage.requiredQuantity(quantity);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Purchase Request by Store Manager, request ID is " + PRid);
		basePageNew.validateSubmission();
		basePageNew.logout();
		
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "PurchaseRequest")
	public void viewData(String manager, String password, String product, String quantity, String date,String approver, 
			String receipt, String keeper, String RFID, String serialNo, String aisle, String shelf) throws Throwable
	{

		basePageNew.login(manager,password);
		basePageNew.sleep();
	    homePageManager.navigatePurchaserequest();
	    homePageManager.clickPurchaseRequestAdd();
		String  PRid = purchaseRequestPage.getPRid();
		basePageNew.clickAdd();
		purchaseRequestPage.productName(product);
  	    purchaseRequestPage.requiredQuantity(quantity);
		
		Reporter.log("🎯 Purchase Request by Store Manager, request ID is " + PRid);
		basePageNew.sleep();
		basePageNew.clickBackBtn();
		basePageNew.clickOK();
		homePageManager.navigatePurchaserequest();
		homePageManager.clickPurchaseRequestView();
		viewDataPage.checkPRInTable(PRid);
		basePageNew.logout();
		
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "PurchaseRequest")
	public void rejectPR(String manager,String password, String product, String quantity, String date, String approver, 
			  String keeper, String RFID, String serialNo, String aisle, String shelf, String admin) throws Throwable
	{
	    
		basePageNew.login(manager, password);
		basePageNew.sleep();
	    homePageManager.navigatePurchaserequest();
	    homePageManager.clickPurchaseRequestAdd();
		String  PRid = purchaseRequestPage.getPRid();
		basePageNew.clickAdd();
		purchaseRequestPage.productName(product);
  	    purchaseRequestPage.requiredQuantity(quantity);
		purchaseRequestPage.requiredDate(date);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Purchase Request by Store Manager, request ID is " + PRid);
		basePageNew.validateSubmission();
		basePageNew.logout();
	
		basePageNew.login(approver, password);
		basePageNew.sleep();
		basePageNew.clickArrowBtn();
		approvePRPage.dashboard();
		approvePRPage.approvePR(PRid,"REJECTED", "Purchase Request rejected");
		basePageNew.clickSubmitforApprover();
		Reporter.log("🎯 Purchase Request " + PRid + " is rejected by Procurement");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(manager, password);
		homePageManager.clickArrowBtn();
		homePageManager.clickIObtn();
		homePageManager.navigateReceipt();
		String INnumber = receiptStoreManagerPage.getINnumber();
		System.out.println(INnumber);
		Reporter.log("🎯 The inward ID of "+ PRid+ " is "+ INnumber);
		receiptStoreManagerPage.receiptType("Purchase Request");
		receiptStoreManagerPage.checkPRidExists(PRid);
		receiptStoreManagerPage.quantityReceived(quantity);
		basePageNew.clickSubmit();
		Reporter.log("Receipt by Store manager");
		basePageNew.validateSubmission();
		basePageNew.logout();
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "ReceiptByDesignatedManager")
	public void receiptByDesignatedManager(String manager, String password, String product, String quantity, String date,String approver, 
			String receipt, String keeper, String RFID, String serialNo, String aisle, String shelf) throws Throwable
	
	{
		basePageNew.login(manager, password);
		basePageNew.sleep();
	    homePageManager.navigatePurchaserequest();
	    homePageManager.clickPurchaseRequestAdd();
		String  PRid = purchaseRequestPage.getPRid();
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
		approvePRPage.approvePR(PRid, "APPROVED", "Purchase Request approved");
		basePageNew.clickSubmitforApprover();
		Reporter.log("🎯 Purchase Request " +PRid + " is approved by Procurement");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(receipt, password);
		homePageManager.clickArrowBtn();
		homePageManager.clickIObtn();
		homePageManager.navigateReceipt();
		String INnumber = receiptStoreManagerPage.getINnumber();
		System.out.println(INnumber);
		Reporter.log("🎯 The inward ID of "+ PRid+ " is "+ INnumber);
		receiptStoreManagerPage.receiptType("Purchase Request");			
		receiptStoreManagerPage.checkPRidExists(PRid);
		receiptStoreManagerPage.quantityReceived(quantity);
		basePageNew.clickSubmit();
		Reporter.log("Receipt by Store manager");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "DispatchByDesignatedKeeper")
	public void dispatchByDesignatedkeeper(String manager, String password, String product, String quantity, String date,String approver, 
			String receipt, String keeper, String RFID, String serialNo, String aisle, String shelf) throws Throwable
	
	{
	
		basePageNew.login(manager, password);
		basePageNew.sleep();
	    homePageManager.navigatePurchaserequest();
	    homePageManager.clickPurchaseRequestAdd();
		String  PRid = purchaseRequestPage.getPRid();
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
		approvePRPage.approvePR(PRid, "APPROVED", "Purchase Request approved");
		basePageNew.clickSubmitforApprover();
		Reporter.log("🎯 Purchase Request " + PRid + " is approved by Procurement");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(receipt, password);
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
		basePageNew.clickArrowBtn();
		homePageKeeper.navigateAssetOnboarding();
		assetOnboardingPage.selectPurchaseReceiptNo(INnumber);
		assetOnboardingPage.selectProduct(product);
		basePageNew.clickAdd();
		assetOnboardingPage.horizontalScroll();
		assetOnboardingPage.enterRFID(RFID);
		assetOnboardingPage.enterSerialNo(serialNo);
		assetOnboardingPage.enterAisle(aisle);
		assetOnboardingPage.enterShelf(shelf);
		assetOnboardingPage.validateQuantity(quantity);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Asset Onboarding by Store Keeper");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
	}
	
}
