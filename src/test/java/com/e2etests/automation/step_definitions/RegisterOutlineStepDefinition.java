package com.e2etests.automation.step_definitions;

import org.junit.Assert;

import com.e2etests.automation.page_objects.RegisterOutlinePage;
import com.e2etests.automation.utils.Setup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterOutlineStepDefinition {
	
	private RegisterOutlinePage registerOutlinePage;

	public RegisterOutlineStepDefinition() {
		this.registerOutlinePage = new RegisterOutlinePage();
	}
	
	@Given("je me connecte sur l application Mercury Tours")
	public void jeMeConnecteSurLApplicationMercuryTours() {
		registerOutlinePage.goToUrl();
	}

	@When("je clique sur le bouton register")
	public void jeCliqueSurLeBoutonRegister() {
		registerOutlinePage.clickbtnregister();
	}
	@When("je saisie data dans le champs firstname {string}")
	public void jeSaisieDataDansLeChampsFirstname(String firstname) {
		registerOutlinePage.fillFirstName(firstname);
	}
	@When("je saisie data dans le champs lastname {string}")
	public void jeSaisieDataDansLeChampsLastname(String lastname) {
		registerOutlinePage.fillLastName(lastname);
	}
	@When("je saisie data dans le champs phone {string}")
	public void jeSaisieDataDansLeChampsPhone(String phone) {
		registerOutlinePage.fillPhone(phone);
	}
	@When("je saisie data dans le champs email {string}")
	public void jeSaisieDataDansLeChampsEmail(String email) {
		registerOutlinePage.fillEmail(email);
	}
	@When("je saisie data dans le champs address {string}")
	public void jeSaisieDataDansLeChampsAddress(String address) {
		registerOutlinePage.fillAddress(address);
	}
	@When("je saisie data dans le champs city {string}")
	public void jeSaisieDataDansLeChampsCity(String city) {
		registerOutlinePage.fillCity(city);
	}
	@When("je saisie data dans le champs state {string}")
	public void jeSaisieDataDansLeChampsState(String state) {
		registerOutlinePage.fillState(state);
	}
	@When("je saisie data dans le champs postal code {string}")
	public void jeSaisieDataDansLeChampsPostalCode(String postalcode) {
		registerOutlinePage.fillPostalCode(postalcode);
	}
	@When("je choisi data dans le champs contry {string}")
	public void jeChoisiDataDansLeChampsContry(String country) {
		registerOutlinePage.fillCountry(country);
	}
	@When("je saisie data dans le champs username {string}")
	public void jeSaisieDataDansLeChampsUsername(String username) {
		registerOutlinePage.fillUserName(username);
	}
	@When("je saisie data dans le champs password {string}")
	public void jeSaisieDataDansLeChampsPassword(String password) {
		registerOutlinePage.fillPassword(password);
	}
	@When("je resaisie data dans le champs confirm password {string}")
	public void jeResaisieDataDansLeChampsConfirmPassword(String password) {
		registerOutlinePage.fillConfirmPassword(password);
	}

	@When("je clique sur le bouton envoyer")
	public void jeCliqueSurLeBoutonEnvoyer() {
		registerOutlinePage.clickOnBtnSubmit();
	}

	@Then("je me redirige vers la page d accueil {string}")
	public void jeMeRedirigeVersLaPageDAccueil(String url) {
		String currentUrl = Setup.getDriver().getCurrentUrl();
		Assert.assertEquals(url, currentUrl);
	}





}
