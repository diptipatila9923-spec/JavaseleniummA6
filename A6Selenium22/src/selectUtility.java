import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class selectUtility 
{
			// To select an option by its visible text
	
	public void selectByVisibleTextMethod(WebElement dropdownElement, String visibletext)
	{
		Select sel = new Select(dropdownElement);
		sel.selectByVisibleText(visibletext);
		
	}
}


/*public void buyProduct(String city, String address1, String pincode, String phoneNo)
 * {SelectUtility su = new SelectUtility();
 * su.selectByVisibleTextMethod(billingAddressCountryDD, "India");
 * 
 * cityTB.sendkeys(city);
 * addressTB.sendkeys(address1);
 * pincodeTB.sendkeys(pinCode);
 * phoneNoTB.sendkeys(PhoneNo);
 * billingAddressContinueButton.click();
 * shippingAddressMethodContinueButton.click();
 * shippingMethodContinueButton.click();
 * paymentMethodcontinueButton.click();
 * confirmOrderConfirmButton.click();
 * }
 * }
 */