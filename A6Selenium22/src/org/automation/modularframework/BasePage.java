package org.automation.modularframework;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BasePage
{
	@FindBy(linkText = "Register") private WebElement registerLink;
	@FindBy(linkText = "Log in") private WebElement loginLink;
	@FindBy(xpath = "//span[text()='Shopping cart']") private WebElement shoppingCarLinkt;
	@FindBy(xpath = "//span[text()='wishlist']") private WebElement wishlistLink;
	public Object getElectronicsLink() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
