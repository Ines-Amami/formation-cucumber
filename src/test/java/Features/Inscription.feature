Feature:tester la fonctionnalité d'inscription
Scenario:tester l'inscription avec données valides
  Given je suis sur le suite automation test store
  When je clique sur le bouton login register
  And je clique sur le bouton continue
  And je saisie first name
  And je saisie last name
  And je saisie mail
  And je saisie telephone
  And je saisie company
  And je saisie adresse
  And je saisie city
  And je saisie country
  And je saisie region
  And je saisie zipcode
  And je saisie loginname
  And je saisie password
  And je saisiepassword confirm
  And je clique sur le bouton subscribe
  And je clique sur le bouton policy privacy
  And je clique sur le bouton final
  Then je redirige vers la page home