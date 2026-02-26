package test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestSample extends BaseTestNew
{
	
	String STRid;
	String UPC;
	String INnumber;

	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void requestRaise(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	{
		Reporter.log("🚀 Stock Transfer Request Approval flow");
		
		basePageNew.login(manager1, password);
        homePageManager.navigateTranferRequest();
        STRid = stockTransferPage.getSTRid();
        System.out.println(STRid);
        basePageNew.clickAdd();
        stockTransferPage.selectProduct(product);
        stockTransferPage.requiredQuantity(quantity);
        stockTransferPage.requiredOn(date);
        basePageNew.clickSubmit();
        Reporter.log("🎯 Stock Transfer Request is raised by Store Manager1, request ID is: "+ STRid);
        basePageNew.validateSubmission();
        basePageNew.logout();
	}
	

	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void requestApproval(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	{
		basePageNew.login(approver, password);
        approveSTRPage.approveSTR(STRid);
        approveSTRPage.assignStore(store);
        basePageNew.clickSubmitforApprover();
        Reporter.log("🎯 Stock Transfer Request " + STRid + " is approved by Procurement");
        basePageNew.validateSubmission();
		basePageNew.logout();
		
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void requestIssuance(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	{
		basePageNew.login(manager2, password);
		homePageManager.clickArrowBtn();
		homePageManager.clickIObtn();
		homePageManager.navigateIssuance();
		issuanceStoreManagerPage.selectTypeofIssuance("Stock Transfer");
		issuanceStoreManagerPage.transferID(STRid);
		issuanceStoreManagerPage.quantityDispatched(quantity);
		basePageNew.clickSubmit();
		Reporter.log("🎯 Issuance raised by Store Manager2 for "+ STRid);
		basePageNew.validateSubmission();
		basePageNew.logout();
		
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void requestDispatch(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	{
		basePageNew.login(keeper2, password);
		homePageManager.clickArrowBtn();
		homePageKeeper.navigateAssetManagement();
		homePageKeeper.navigateAssetDispacth();
		assetDispatchKeeperPage.dispatchType("Stock Transfer Dispatch to Store");
		assetDispatchKeeperPage.transferNumber(STRid);
		assetDispatchKeeperPage.product(product);
		basePageNew.clickAdd();
		UPC =  assetDispatchKeeperPage.getUPC();
		Reporter.log(UPC);
		assetDispatchKeeperPage.enterRFID(RFID);
        assetDispatchKeeperPage.enterSerialNo(serialNo);
        Reporter.log("🎯 Dispatch is done by Store Keeper2 for "+ STRid);
        assetDispatchKeeperPage.validateQuantity(quantity);
        basePageNew.clickSubmit();
        basePageNew.validateSubmission();
        basePageNew.logout();
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void requestReceipt(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	{
		    basePageNew.login(manager1, password);
	        homePageManager.clickArrowBtn(); 
			homePageManager.clickIObtn();
			homePageManager.navigateReceipt();
			INnumber = receiptStoreManagerPage.getINnumber();
			receiptStoreManagerPage.receiptType("Stock Transfer");
			receiptStoreManagerPage.chooseReceiptSTRID(STRid);
			receiptStoreManagerPage.quantityReceived(quantity);
			basePageNew.clickSubmit();
			Reporter.log("🎯 Receipt raised by Store Manager1 for "+ STRid);
			basePageNew.validateSubmission();
	        basePageNew.logout();
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void assetReceipt(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	
	{
		    basePageNew.login(keeper1, password);
	        basePageNew.clickArrowBtn();
	        homePageKeeper.navigateAssetManagement();
	        homePageKeeper.navigateAssetReceipt();
	        assetReceiptKeeperPage.selectReceiptNo(INnumber);
	        assetReceiptKeeperPage.selectUPC(UPC);
	        assetReceiptKeeperPage.enterRFID(assetRFID);
	        assetReceiptKeeperPage.enterSerialNo(assetSerialNo);
	        Reporter.log("🎯 Asset Receipt raised by Store Keeper1 for "+ STRid);
	        assetReceiptKeeperPage.validateQuantity(quantity);
	        basePageNew.clickSubmit();
	        basePageNew.validateSubmission();
	        basePageNew.logout();
	}
	
	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "StockTransferRequest")
	public void searchRFID(String manager1, String password, String product, String quantity, String date, String approver, String store,
			String keeper1, String RFID, String serialNo, String manager2, 
			String keeper2, String assetRFID, String assetSerialNo, String admin) throws Throwable 
	
	
	{
		basePageNew.login(admin, password);
		basePageNew.clickArrowBtn();
		administratorHomePage.navigateAssetHistory();
		searchAppPage.enterRFID(assetRFID);
		searchAppPage.searchAndDisplayRFID(assetRFID);
		basePageNew.logout();
		
		Reporter.log("🏁 Stock Transfer Request Approval Flow is completed" );
	}
	
	
	
}
	

