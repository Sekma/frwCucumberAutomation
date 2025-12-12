Feature: Je verifie la page de register
  Entant que utilisateur je souhaite m inscrire au site Mercury

  @register
  Scenario: Je verifie la page de register
  Given je me connecte sur la page de register
  When je saisie First Name "Hedi"
  And je saisie Last Name "Sekma"
  And je saisie Phone "123456"
  And je saisie Email "sekma@gmail.com"
  And je saisie Address "000 Av 01"
  And je saisie City "city"
  And je saisie State "Bizerte"
  And je saisie Postal Code "7000"
  And je choisi Contry "TUNISIA"
  And je saisie User Name "Hedi"
  And je saisie password "123456"
  And je resaisie password "123456"
  And je clique sur le bouton Envoyer
  Then je me redirige vers la page register "https://demo.guru99.com/test/newtours/register_sucess.php"