 @tag
Feature: Je verifie la page d authentification
  Entant que utilisateur je souhaite me connecter au site Mercury

 
  @tag2
  Scenario Outline: Remplire le formulaire register
    Given je me connecte sur l application Mercury
    When je clique sur le bouton register
    And je saisie data dans le champs username "<firstName>"
    And je saisie data dans le champs lastname "<lastName>"
    

    Examples: 
      | firstName  | lastName |
      | Hedi | Sekma |
      | Mohamed | Name |