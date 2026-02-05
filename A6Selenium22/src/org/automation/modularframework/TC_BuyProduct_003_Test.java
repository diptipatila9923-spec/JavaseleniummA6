package org.automation.modularframework;
import org.testng.annotations.Test;


public class TC_BuyProduct_003_Test 
{

	@Test
	
     public void buyProductMethod()
     {
		 	BasePage bp = new BasePage(driver);
		 	bp.getElectronicsLink().click();
		 	
		 	ElectronicsPage ep = new ElectronicsPage(driver);
		 	ep.getCellPhoneLink().click();
		 	
		 	CellPhonePage cpp = new CellPhonePage(driver);
		 	cpp.getCellPhoneAddToCartButton().click();
		 	
		 	SoftAssert sa = new SoftAssert();
		 	sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(),true,"Product is not added");
		 	
     }
}
