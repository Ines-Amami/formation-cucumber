Feature:tester la fonctionnalité de login Invalide
  Scenario Outline:tester login avec données Invalide
    Given je suis sur le site suit automation test
    When je clique sur le bouton pour regist
    And je tape "<username>"
    And je saisie  "<password>"
    And jes cliques sur le bouton login
    Then Echecs de redirection vers la page home et afichage de message erreur
    Examples:
    |    username       | password       |
    |      inesamamii   |    ines123     |
    |    inesamami      |     123iness   |
    |      inesamamiii  |    123iness    |

