package org.automation.modularframework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage 
{
	

	@FindBy(id = "BillingNewAddress_CountryId") private WebElement billingAddressCountryDD;
	@FindBy(id = "BillingNewAddress_Select") private WebElement billingAddressNewAddressDD;
	@FindBy(id = "BillingNewAddress_City") private WebElement cityTB;
	@FindBy(id = "BillingNewAddress_Address1") private WebElement address1Tb;
	@FindBy(id = "BillingNewAddress_ZipPostalCode") private WebElement pincodeTB;
	@FindBy(id = "BillingNewAddress_PhoneNumber") private WebElement phoneNubberTB;
	@FindBy(xpath = "//input[@onClick='Billing.save()']")
	private WebElement billingAddressContinueButton;
	
	@FindBy(id = "shipping-address-select") private WebElement shippingAddressDD;
	
	@FindBy(xpath = "//input[@onClick='shipping.save()']")
	private WebElement shippingAddressContinueButton;
	
	@FindBy(xpath = "//input[@onClick='ShippingMethod.save()']")
	private WebElement shippingMethodContinueButton;
	
	@FindBy(xpath = "//input[@onClick='paymentMethod.save()']")
	private WebElement paymentMethodContinueButton;
	
	@FindBy(xpath = "//input[@onClick='paymentInfo.save()']")
	private WebElement paymentInfoContinueButton;
	
	@FindBy(xpath = "//input[@onClick='ConfirmOrder.save()']")
	private WebElement confirmOrderConfirmButton;
	
	
	//Initialization
	
	public CheckoutPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	//Utilization
	public WebElement getBillingAddressCountryDD() {
		return billingAddressCountryDD;
	}


	public WebElement getCityTB() {
		return cityTB;
	}


	public WebElement getAddress1Tb() {
		return address1Tb;
	}


	public WebElement getPincodeTB() {
		return pincodeTB;
	}


	public WebElement getPhoneNubberTB() {
		return phoneNubberTB;
	}


	public WebElement getBillingAddressContinueButton() {
		return billingAddressContinueButton;
	}


	public WebElement getShippingAddressDD() {
		return shippingAddressDD;
	}


	public WebElement getShippingAddressContinueButton() {
		return shippingAddressContinueButton;
	}


	public WebElement getShippingMethodContinueButton() {
		return shippingMethodContinueButton;
	}


	public WebElement getPaymentMethodContinueButton() {
		return paymentMethodContinueButton;
	}


	public WebElement getPaymentInfoContinueButton() {
		return paymentInfoContinueButton;
	}


	public WebElement getConfirmOrderConfirmButton() {
		return confirmOrderConfirmButton;
	}

}
