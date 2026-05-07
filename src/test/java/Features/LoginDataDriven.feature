Feature:tester la fonctionnalité data driven login
  Scenario:tester login avec données valides
    Given je sui sur le suite automation test
    When je clique sur le bouton pour registe
    And je saisie login "inesamami"
    And je saisie la password "123ines"
    And je clique sur le btn login
    Then je rediriges ver la page home