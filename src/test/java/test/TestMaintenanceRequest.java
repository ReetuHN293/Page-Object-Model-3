package test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestMaintenanceRequest extends BaseTestNew
{
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "MaintenanceRequest")
	public void maintenanceRequest(String user, String password, String RFID,String date, String approver, 
			String service, String type, String description, String admin) throws Throwable
    {
		basePageNew.login(user, password);
		basePageNew.clickArrowBtn();
		homePageUser.navigateMyAssets();
		homePageUser.navigateMaintenanceRequestBtn();
		String SRQid = maintenanceRequestPage.getSRQid();
		String UPC = maintenanceRequestPage.getUPC();
		String Product = maintenanceRequestPage.getProduct();
		maintenanceRequestPage.enterRFID(RFID);
		basePageNew.sleep();
		maintenanceRequestPage.typeOfMaintenance(type);
		maintenanceRequestPage.assetDescription(description);
		maintenanceRequestPage.requiredBy(date);
		maintenanceRequestPage.imageUpload();
		basePageNew.sleep();
		Reporter.log("🎯 User raised a maintenance request for "+ Product + ", SRQid is " + SRQid);
		Reporter.log ("🔍 UPC for the " + Product + "is" + UPC);
		basePageNew.clickSubmit();
		basePageNew.validateSubmission();
		basePageNew.logout();

		basePageNew.login(approver, password);
		basePageNew.clickArrowBtn();
		approveMaintenanceRequestPage.navigateMaintenanceApprovalDashboard();
		approveMaintenanceRequestPage.approveSRQ(SRQid);
		basePageNew.clickSubmitforApprover();
		Reporter.log ("🎯 Approved Maintenance Request " + SRQid);
		basePageNew.validateSubmission();
		basePageNew.logout();

		basePageNew.login(service, password);
		homePageManager.clickArrowBtn();
		homePageServiceCenter.clickAssetMaintenance();
		homePageServiceCenter.navigateAssetReceipt();
		String Href = maintenanceReceiptPage.getHref();
		Reporter.log("🔍 Reference number is:" + Href );
		maintenanceReceiptPage.maintenanceRequestNo(SRQid);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Receipt is issued by Servivce Center");
		basePageNew.validateSubmission();
		
		homePageServiceCenter.navigateAssetDispatch();
		maintenanceDisptachPage.receiptNumber(SRQid);
		maintenanceDisptachPage.imageUpload();
		basePageNew.clickSubmit();
		Reporter.log("🎯 Dispatch done by Service Center");
		basePageNew.validateSubmission();
		basePageNew.logout();

		basePageNew.login(user, password);
		homePageUser.navigateAckReceiptBtn();
		acknowledgeReceiptPage.typeOfTransaction("Maintenance Request");
		acknowledgeReceiptPage.maintenanceRequestNo(SRQid);
		acknowledgeReceiptPage.uploadImage1();
		acknowledgeReceiptPage.uploadImage2();
		basePageNew.clickSubmit();
		Reporter.log("🎯 User acknowledged the receipt while receiving");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(admin, password);
		basePageNew.clickArrowBtn();
		administratorHomePage.navigateAssetHistory();
		searchAppPage.enterRFID(RFID);
		searchAppPage.searchAndDisplayRFID(RFID);
		basePageNew.logout();
		
		Reporter.log("🏁 Maintenance Request Approval Flow is completed" );
    
    }
	
}
