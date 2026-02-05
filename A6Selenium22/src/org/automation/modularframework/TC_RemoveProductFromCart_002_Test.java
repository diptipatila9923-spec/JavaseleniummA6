package org.automation.modularframework;
import java.sql.Driver;

import org.slf4j.helpers.Reporter;
import org.testng.annotations.Test;
public class TC_RemoveProductFromCart_002_Test extends BaseTest
{
	@Test
	public void removeproductFromCartMethod() 
	{
		BasePage bp = new BasePage(driver);
		bp.getElectronicsLink().click();
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhoneLink().click();
		
		CellphonesPage cpp = new CellphonePage(driver);
		cpp.getCellPhoneAddToCartButton().click();
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(cpp.getProductAddedToCartMsg().isDisplayed(), true, "product is not added to cart");
		
		bp.getShoppingCartLink().click;
		
		ShoppingCartPage scp = new ShoppingCartPage(driver);
		scp.removeSmartPhoneMethod();
		
		try
		{
			if(scp.getSSmartphoneCartItem().isDisplayed())
			{
			Reporter.log("product is not removed from cart !!",true);
		}
		}
		catch(Exception e)
		{
			
		}
		
	}

}
