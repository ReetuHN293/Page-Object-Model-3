package test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestAssetRequest extends BaseTestNew
{
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "AssetRequest")
	public void assetRequestbyUser(String user, String password,String product,String quantity, String date, String approver,
			String manager, String keeper, String RFID, String serialNo, String admin ) throws Throwable
	{
		Reporter.log("🚀 Asset Request Approval flow");
		
		basePageNew.login(user,password);
		basePageNew.clickArrowBtn();
		homePageUser.navigateAssetRequestBtn();
		homePageUser.clickAssetRequestAdd();
		String ISRid =  assetRequestByUserPage.getISRid();
		basePageNew.clickAdd();
		assetRequestByUserPage.assetName(product);
		assetRequestByUserPage.requiredQuantity(quantity);
		assetRequestByUserPage.requiredDate(date);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Asset Request raised by User, request ID is: " + ISRid);
		basePageNew.validateSubmission();
        basePageNew.logout();
       
        basePageNew.login(approver, password);
		approveAssetRequestPage.approveISR(ISRid);
		basePageNew.clickSubmitforApprover();
		Reporter.log("🎯 Asset Request approval by Procurement");
		basePageNew.validateSubmission();
		basePageNew.logout();

		basePageNew.login(manager, password);
        homePageManager.clickArrowBtn(); 
		homePageManager.clickIObtn();
		homePageManager.navigateIssuance();
		issuanceStoreManagerPage.selectTypeofIssuance("Issuance");
		issuanceStoreManagerPage.issuanceID(ISRid);
        issuanceStoreManagerPage.quantityDispatched(quantity);
        basePageNew.clickSubmit();
        Reporter.log("🎯 Issuance done by Store manager");
        basePageNew.validateSubmission();
        basePageNew.logout();
        
        basePageNew.login(keeper, password);
        basePageNew.clickArrowBtn();
        homePageKeeper.navigateAssetManagement();
        homePageKeeper.navigateAssetDispacth();
        assetDispatchKeeperPage.dispatchType("Asset Dispatch to User");
        assetDispatchKeeperPage.issuanceNumber(ISRid);
        assetDispatchKeeperPage.product(product);
        basePageNew.clickAdd();
        assetDispatchKeeperPage.enterRFID(RFID);
        assetDispatchKeeperPage.enterSerialNo(serialNo);
        assetDispatchKeeperPage.validateQuantity(quantity);
        basePageNew.clickSubmit();
        Reporter.log("🎯 Dispatch done by Store keeper");
        basePageNew.validateSubmission();
        basePageNew.logout();
        
        basePageNew.login(user, password);
		homePageUser.navigateAckReceiptBtn();
		acknowledgeReceiptPage.typeOfTransaction("Asset Request");
		acknowledgeReceiptPage.assetRequestNo(ISRid);
		acknowledgeReceiptPage.uploadImage1();
		acknowledgeReceiptPage.uploadImage2();
		basePageNew.sleep();
		basePageNew.clickSubmit();
		Reporter.log("🎯 User Acknowledged the receipt while receiving");
		basePageNew.validateSubmission();
        basePageNew.logout();
        
        basePageNew.login(admin, password);
		basePageNew.clickArrowBtn();
		administratorHomePage.navigateAssetHistory();
		searchAppPage.enterRFID(RFID);
		searchAppPage.searchAndDisplayRFID(RFID);
		basePageNew.logout();
        
        Reporter.log("🏁 Asset Request Approval Flow is completed" );
}
}
