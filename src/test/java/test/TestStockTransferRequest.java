package test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestStockTransferRequest extends BaseTestNew
{
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void stockTransferRequest(String manager1, String password, String product, String quantity, String date, String approver, String store, String manager2,
			String keeper2, String RFID, String serialNo,  
			String keeper1, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	{
		Reporter.log("🚀 Stock Transfer Request Approval flow");
		
//        basePageNew.login(manager1, password);
//        homePageManager.navigateTranferRequest();
//        String STRid = stockTransferPage.getSTRid();
//        System.out.println(STRid);
//        basePageNew.clickAdd();
//        stockTransferPage.selectProduct(product);
//        stockTransferPage.requiredQuantity(quantity);
//        stockTransferPage.requiredOn(date);
//        basePageNew.clickSubmit();
//        Reporter.log("🎯 Stock Transfer Request is raised by Store Manager1, request ID is: "+ STRid);
//        basePageNew.validateSubmission();
//        basePageNew.logout();
        
//        basePageNew.login(approver, password);
//        approveSTRPage.approveSTR("STR -2924");
//        approveSTRPage.assignStore(store);
//        basePageNew.clickSubmitforApprover();
//        Reporter.log("🎯 Stock Transfer Request " + "STR -2966" + " is approved by Procurement");
//        basePageNew.validateSubmission();
//		basePageNew.logout();
		
		basePageNew.login(manager2, password);
		Thread.sleep(3000);
		homePageManager.clickArrowBtn();
		homePageManager.clickIObtn();
		homePageManager.navigateIssuance();
		issuanceStoreManagerPage.selectTypeofIssuance("Stock Transfer");
		issuanceStoreManagerPage.transferID("STR -2966");
		issuanceStoreManagerPage.quantityDispatched(quantity);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Issuance raised by Store Manager2 for "+ "STR -2966");
		basePageNew.validateSubmission();
		basePageNew.logout();
		
		basePageNew.login(keeper2, password);
		homePageManager.clickArrowBtn();
		homePageKeeper.navigateAssetManagement();
		homePageKeeper.navigateAssetDispacth();
		assetDispatchKeeperPage.dispatchType("Stock Transfer Dispatch to Store");
		assetDispatchKeeperPage.transferNumber("STR -2966");
		assetDispatchKeeperPage.product(product);
		basePageNew.clickAdd();
		String UPC =  assetDispatchKeeperPage.getUPC();
		Reporter.log(UPC);
		assetDispatchKeeperPage.enterRFID(RFID);
        assetDispatchKeeperPage.enterSerialNo(serialNo);
        Reporter.log("🎯 Dispatch is done by Store Keeper2 for "+ "STR -2966");
        assetDispatchKeeperPage.validateQuantity(quantity);
        basePageNew.clickSubmit();
        basePageNew.validateSubmission();
        basePageNew.logout();
        
        basePageNew.login(manager1, password);
        homePageManager.clickArrowBtn(); 
		homePageManager.clickIObtn();
		homePageManager.navigateReceipt();
		String INnumber = receiptStoreManagerPage.getINnumber();
		receiptStoreManagerPage.receiptType("Stock Transfer");
		receiptStoreManagerPage.chooseReceiptSTRID("STR -2962");
		receiptStoreManagerPage.quantityReceived(quantity);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Receipt raised by Store Manager1 for "+ "STR -2966");
		basePageNew.validateSubmission();
        basePageNew.logout();
        
        basePageNew.login(keeper1, password);
        basePageNew.clickArrowBtn();
        homePageKeeper.navigateAssetManagement();
        homePageKeeper.navigateAssetReceipt();
        assetReceiptKeeperPage.selectReceiptNo(INnumber);
        assetReceiptKeeperPage.selectUPC(UPC);
        assetReceiptKeeperPage.enterRFID(assetRFID);
        assetReceiptKeeperPage.enterSerialNo(assetSerialNo);
        Reporter.log("🎯 Asset Receipt raised by Store Keeper1 for "+ "STR -2966");
        assetReceiptKeeperPage.validateQuantity(quantity);
        basePageNew.clickSubmit();
        basePageNew.validateSubmission();
        basePageNew.logout();
        
        basePageNew.login(admin, password);
		basePageNew.clickArrowBtn();
		administratorHomePage.navigateAssetHistory();
		searchAppPage.enterRFID(assetRFID);
		searchAppPage.searchAndDisplayRFID(assetRFID);
		basePageNew.logout();
		
        Reporter.log("🏁 Stock Transfer Request Approval Flow is completed" );
	
	}
	
}
