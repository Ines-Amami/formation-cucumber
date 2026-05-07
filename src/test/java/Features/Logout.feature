Feature:tester la fonctionnalité de logout
  Scenario:tester login avec données valides
    Given je suis sur les suites automation test
    When jes clique sur le boutons pour registers
    And jes saisie login name
    And jes saisie la password
    And jes clique sur le bouton login
    And jes clique sur le bouton logoff
    Then jes redirig ver la page home