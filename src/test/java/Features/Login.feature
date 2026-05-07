Feature:tester la fonctionnalité de login
  Scenario:tester login avec données valides
    Given je suis sur le suite automation test
    When je clique sur le bouton pour register
    And je saisie login name
    And je saisie la password
    And je clique sur le bouton login
    And je clique sur le bouton logoff
    Then je redirig ver la page home

