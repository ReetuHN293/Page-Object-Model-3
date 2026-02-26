package test;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ValidateViewData extends TestPurchaseRequest
{

	@Test(priority = 1, groups = { "smoke", "regression" }, dataProvider = "PurchaseRequest")
	public void viewDataTable(String manager, String password, String product, String quantity, String date,String approver, 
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
		
		homePageManager.navigatePurchaserequest();
		homePageManager.clickPurchaseRequestView();
		viewDataPage.dataTable(PRid);
		
		
	}
}
