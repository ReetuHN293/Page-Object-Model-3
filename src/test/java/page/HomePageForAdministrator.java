package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageForAdministrator extends BasePageNew{

	public HomePageForAdministrator(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//button//following::span[contains(text(),'Asset History')]")
	private WebElement assetHistory;
	
	@FindBy (xpath = "//button//following::span[contains(text(),'Asset Inventory')]")
	private WebElement assetInventory;
	
	@FindBy (xpath = "//div[contains(text(),'Store')]//following::button[@type='button'][1]")
	private WebElement navigateStore;
	
	@FindBy (xpath = "//div[contains(text(),'Store')]//following::a//span[contains(text(),'Add Data')]")
	private WebElement storeAdd;
	
	@FindBy (xpath = "//div[contains(text(),'Store')]//following::a//span[contains(text(),'Add Data')]")
	private WebElement storeView;
	
	@FindBy (xpath = "//div[contains(text(),'Category')]//following::button[@type='button'][1]")
	private WebElement navigateCategory;
	
	@FindBy (xpath = "//div[contains(text(),'Category')]//following::a//span[contains(text(),'Add Data')]")
	private WebElement categorgyAdd;
	
	@FindBy (xpath = "//div[contains(text(),'Category')]//following::a//span[contains(text(),'View Data')]")
	private WebElement categoryView;
	
	@FindBy (xpath = "//div[contains(text(),'Product')]//following::button[@type='button'][1]")
	private WebElement navigateProduct;
	
	@FindBy (xpath = "//div[contains(text(),'Product')]//following::a//span[contains(text(),'View Data')]")
	private WebElement productView;
	
	@FindBy (xpath = "//div[contains(text(),'Product')]//following::a//span[contains(text(),'Add Data')]")
	private WebElement productAdd;


	public void navigateAssetHistory()
	{
		try {
			sleep();
			waitForVisibalityOfElement(driver, assetHistory);
			assetHistory.click();
		}
		catch(Exception e)
		{
			sleep();
			waitForVisibalityOfElement(driver, assetHistory);
			assetHistory.click();
		}
	}


}