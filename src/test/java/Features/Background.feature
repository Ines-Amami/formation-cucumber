@Senariocomplet
Feature: Tester le suite SwagLabs
  En tant que utilisateur je veux tester le site swag Labs
Background: Je veux tester la connexion et l' ajout d'un panier
  Given Je me rends sur le site SwagLabs
  When Je saisie le username
  And Je saisie le password
  And  Je clique sur le bouton login
  Then La page des produit s'affiche
  When Je clique sur le bouton AddTOCart du produit BackPack
  And Je clique sur le bouton AddTOCart du produit T-Shirt
  Then Les produit s ajout dans le panier

@Suppressionproduit
Scenario: Je souhaite tester la suppression du produit du panier
  When Je clique sur panier
  And Je clique sur le bouton remove
  Then Le produit sera supprime du panier

@Checkout
Scenario: Je souhaite tester la checkout des données personnels
  When Je clique sur l icone panier
  And Je clique  sur le bouton checkout
  When  Je rempli le firstname
  And  je saisie le lastname
  And je saisie le code postal
  And je clique sur le bouton continu
  Then une page overview s affiche
  When je clique sur le bouton finish
  And je clique sur le bouton BackHome
  Then Je retourne vers la page du produit


