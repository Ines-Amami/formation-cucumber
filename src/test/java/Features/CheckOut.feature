Feature:tester la fonctionnalité pour checkOut
  Scenario:tester l'ajouter d'un panier
    Given je suis sur le sites suites automation test
    When je cliques sur le boutons pour register
    And je saisies logins name
    And je saisies le password
    And je cliques sur le boutons logins
    And je clique sur le bouton hOME
    And clique sur le bouton AddTocart
    And je clique sur le bouton cart
    And Je saisi la Quantite
    And je clique sur le bouton Checkout
    And je clique sur le bouton confirm
    Then order processed
