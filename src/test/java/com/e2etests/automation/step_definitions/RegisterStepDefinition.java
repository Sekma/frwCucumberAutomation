package com.e2etests.automation.step_definitions;

import org.junit.Assert;

import com.e2etests.automation.page_objects.RegisterPage;
import com.e2etests.automation.utils.Setup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepDefinition {
	
	private RegisterPage registerPage;

	public RegisterStepDefinition() {
		this.registerPage = new RegisterPage();
	}

	@Given("je me connecte sur la page de register")
	public void jeMeConnecteSurLaPageDeRegister() {
		registerPage.goToUrl();
	}
	@When("je saisie First Name {string}")
	public void jeSaisieFirstName(String firstname) {
		registerPage.fillFirstName(firstname);
	}
	@When("je saisie Last Name {string}")
	public void jeSaisieLastName(String lastname) {
		registerPage.fillLastName(lastname);
	}
	@When("je saisie Phone {string}")
	public void jeSaisiePhone(String phoneNbr) {
		registerPage.fillPhone(phoneNbr);
	}
	@When("je saisie Email {string}")
	public void jeSaisieEmail(String string) {
		registerPage.fillEmail(string);
	}
	@When("je saisie Address {string}")
	public void jeSaisieAddress(String string) {
		registerPage.fillAddress(string);
	}
	@When("je saisie City {string}")
	public void jeSaisieCity(String string) {
		registerPage.fillCity(string);
	}
	@When("je saisie State {string}")
	public void jeSaisieState(String string) {
		registerPage.fillState(string);
	}
	@When("je saisie Postal Code {string}")
	public void jeSaisiePostalCode(String string) {
		registerPage.fillPostalCode(string);
	}
	@When("je choisi Contry {string}")
	public void jeChoisiContry(String string) {
		registerPage.fillCountry(string);
	}
	@When("je saisie User Name {string}")
	public void jeSaisieUserName(String string) {
		registerPage.fillUserName(string);
	}
	@When("je saisie password {string}")
	public void jeSaisiePassword(String string) {
		registerPage.fillPassword(string);
	}
	@When("je resaisie password {string}")
	public void jeResaisiePassword(String string) {
		registerPage.fillConfirmPassword(string);
	}
	@When("je clique sur le bouton Envoyer")
	public void jeCliqueSurLeBoutonEnvoyer() {
		registerPage.clickOnBtnSubmit();
	}
	@Then("je me redirige vers la page register {string}")
	public void jeMeRedirigeVersLaPageRegister(String text) {
		String url = Setup.getDriver().getCurrentUrl();
		Assert.assertEquals(text, url);
	}




	@When("je clique sur le bouton register")
	public void jeCliqueSurLeBoutonRegister() {
		registerPage.clickbtnregister();
	}
	@When("je saisie data dans le champs username {string}")
	public void jeSaisieDataDansLeChampsUsername(String name) {
		registerPage.fillUserName(name);
	}
	@When("je saisie data dans le champs lastname {string}")
	public void jeSaisieDataDansLeChampsLastname(String last) {
		registerPage.fillLastName(last);
	}



	
}
