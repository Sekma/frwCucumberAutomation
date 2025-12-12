package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class RegisterPage {

private ConfigFileReader configFileReader; 
	
	/** @FindBy **/
@FindBy (how = How.XPATH , using = "//a[normalize-space()='REGISTER']" )
public static WebElement btnregister ; 

	@FindBy(how = How.NAME, using = "firstName")
	public static WebElement firstName;
	
	@FindBy(how = How.NAME, using = "lastName")
	public static WebElement lastName;
	
	@FindBy(how = How.NAME, using = "phone")
	public static WebElement phone;
	
	@FindBy(how = How.ID, using = "userName")
	public static WebElement email;
	
	@FindBy(how = How.NAME, using = "address1")
	public static WebElement address;
	
	@FindBy(how = How.NAME, using = "city")
	public static WebElement city;
	
	@FindBy(how = How.NAME, using = "state")
	public static WebElement state;
	
	@FindBy(how = How.NAME, using = "postalCode")
	public static WebElement postalCode;
	
	@FindBy(how = How.NAME, using = "country")
	public static WebElement country;
	
	@FindBy(how = How.NAME, using = "email")
	public static WebElement userName;
	
	@FindBy(how = How.NAME, using = "password")
	public static WebElement password;
	
	@FindBy(how = How.NAME, using = "confirmPassword")
	public static WebElement confirmPassword;
	
	@FindBy(how = How.NAME, using = "submit")
	public static WebElement btnSubmit;
	
	
	public RegisterPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configFileReader = new ConfigFileReader();
	}
	
	/** Create methods **/
	public void clickbtnregister () {
		btnregister.click(); 
	}
	
	
	
	public void goToUrl() {
		Setup.getDriver().get(configFileReader.getProperties("register.url"));
	}
	
	public void fillFirstName(String firstname) {
		firstName.sendKeys(firstname);
	}
	public void fillLastName(String lastname) {
		lastName.sendKeys(lastname);
	}
	public void fillPhone(String phoneNbr) {
		phone.sendKeys(phoneNbr);
	}
	public void fillEmail(String emailAdrss) {
		email.sendKeys(emailAdrss);
	}
	public void fillAddress(String addreSs) {
		address.sendKeys(addreSs);
	}
	public void fillCity(String ciTy) {
		city.sendKeys(ciTy);
	}
	public void fillState(String states) {
		state.sendKeys(states);
	}
	public void fillPostalCode(String postalcode) {
		postalCode.sendKeys(postalcode);
	}
	public void fillCountry(String counTry) {
		Select dropDownList = new Select(country);
		dropDownList.selectByVisibleText(counTry);
	}
	public void fillUserName(String username) {
		userName.sendKeys(username);
	}
	public void fillPassword(String passWord) {
		password.sendKeys(passWord);
	}
	public void fillConfirmPassword(String confirmpassword) {
		confirmPassword.sendKeys(confirmpassword);
	}
	public void clickOnBtnSubmit() {
		btnSubmit.click();
	}
}
