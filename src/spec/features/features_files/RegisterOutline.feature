 @tag
Feature: Je verifie la page de register
  Entant que utilisateur je souhaite m inscrire au site Mercury

 
  @register-outline
  Scenario Outline: Remplire le formulaire register
    Given je me connecte sur l application Mercury Tours
    When je clique sur le bouton register
    And je saisie data dans le champs firstname "<firstname>"
    And je saisie data dans le champs lastname "<lastname>"
    And je saisie data dans le champs phone "<phone>"
    And je saisie data dans le champs email "<email>"
    And je saisie data dans le champs address "<address>"
  	And je saisie data dans le champs city "<city>"
  	And je saisie data dans le champs state "<state>"
  	And je saisie data dans le champs postal code "<postalcode>"
  	And je choisi data dans le champs contry "<contry>"
  	And je saisie data dans le champs username "<username>"
  	And je saisie data dans le champs password "<password>"
  	And je resaisie data dans le champs confirm password "<password>"
  	And je clique sur le bouton envoyer
  	Then je me redirige vers la page d accueil "https://demo.guru99.com/test/newtours/register_sucess.php"

    Examples: 
      | firstname  | lastname | phone | email | address | city | state | postalcode | contry | username | password |
      | Mohamed | Hedi | 00112233 | hedi@gmail.com | 000 Av 01 | city 1 | Bizerte | 7000 | TUNISIA | MedHedi | 123456 |
      | MedHedi | Sekma | 00445566 | sekma@gmail.com | 001 Rue 02 | city 2 | Tunis | 7003 | TUNISIA | SekmaMed | 456789 |
      
      