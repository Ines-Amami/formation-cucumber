Feature:tester la fonctionnalité pour ajouter un panier
  Scenario:tester l'ajouter d'un panier
    Given je suis sur le site suites automation test
    When je cliques sur le bouton pour register
    And je saisies login name
    And je saisie le password
    And je cliques sur le bouton logins
    And je clique sur le bouton HOME
    And clique sur le bouton AddToCart
    And je clique sur le bouton Cart
    And Je saisi la quantite
    Then un produit est ajouté au panier



