Feature:tester la fonctionnalité de login Invalide
  Scenario:tester login avec données Invalide
    Given je suis sur le site suite automation test
    When je clique sur le bouton pour registers
    And je saisies login name Invalide
    And je saisie la password Invalide
    And je cliques sur le bouton login
    Then Echec de redirection vers la page home et afichage de message erreur
