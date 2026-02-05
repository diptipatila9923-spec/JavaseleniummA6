package org.automation.modularframework;

import org.automation.assertions.ToUnderstandSoftAssert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage
{
	public WebElement getSmartPhoneCartItem() {
		return smartPhoneCartItem;
	}
	public WebElement getUpdateCartButton() {
		return updateCartButton;
	}
	public WebElement getContinueShoppingButton() {
		return continueShoppingButton;
	}
	public WebElement getTermsOfServicesCheckbox() {
		return termsOfServicesCheckbox;
	}
	public WebElement getCheckoutButton() {
		return checkoutButton;
	}
	
	//Operational method /Business Logic
	public void removeSmartPhoneMethod() throws InterruptedException
	{
		smartPhoneCartItem.click();
		Thread.sleep(500);
		updateCartButton.click();
		
	
	}
	
	@FindBy(xpath = "//a[text()='Smartphone']/../..//input[@name='removefromcart']")
	private WebElement smartPhoneCartItem;
	
	
	
	@FindBy(name = "updateCart") private WebElement updateCartButton;
	@FindBy(name = "continueshopping") private WebElement continueShoppingButton;
	@FindBy(id = "termsofservice") private WebElement termsOfServicesCheckbox;
	@FindBy(id = "checkout") private WebElement checkoutButton;
	
	
	
	//Initialization
	
	

}


