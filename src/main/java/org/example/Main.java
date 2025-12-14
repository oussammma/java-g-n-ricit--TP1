package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IMetier<Produit> metier = new MetierProduitImpl();

        metier.add(new Produit(1, "Laptop HP", "HP", 7500.00, "Ordinateur portable performant", 10));
        metier.add(new Produit(2, "Souris", "Logitech", 150.00, "Souris sans fil", 50));
        metier.add(new Produit(3, "Clavier", "Microsoft", 250.00, "Clavier mécanique", 30));

        int choix;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par son id");
            System.out.println("3. Ajouter un nouveau produit dans la liste");
            System.out.println("4. Supprimer un produit par id");
            System.out.println("5. Quitter ce programme");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    afficherProduits(metier);
                    break;
                case 2:
                    rechercherProduit(metier, scanner);
                    break;
                case 3:
                    ajouterProduit(metier, scanner);
                    break;
                case 4:
                    supprimerProduit(metier, scanner);
                    break;
                case 5:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }
        } while (choix != 5);

        scanner.close();
    }

    private static void afficherProduits(IMetier<Produit> metier) {
        System.out.println("\n========== Liste des Produits ==========");
        List<Produit> produits = metier.getAll();
        if (produits.isEmpty()) {
            System.out.println("Aucun produit disponible.");
        } else {
            for (Produit p : produits) {
                System.out.println(p);
            }
        }
    }

    private static void rechercherProduit(IMetier<Produit> metier, Scanner scanner) {
        System.out.print("Entrez l'ID du produit : ");
        long id = scanner.nextLong();
        Produit produit = metier.findById(id);
        if (produit != null) {
            System.out.println("\nProduit trouvé : " + produit);
        } else {
            System.out.println("Aucun produit trouvé avec l'ID : " + id);
        }
    }

    private static void ajouterProduit(IMetier<Produit> metier, Scanner scanner) {
        System.out.println("\n========== Ajouter un Nouveau Produit ==========");
        System.out.print("ID : ");
        long id = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Nom : ");
        String nom = scanner.nextLine();

        System.out.print("Marque : ");
        String marque = scanner.nextLine();

        System.out.print("Prix : ");
        double prix = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Description : ");
        String description = scanner.nextLine();

        System.out.print("Nombre en stock : ");
        int stock = scanner.nextInt();

        Produit nouveauProduit = new Produit(id, nom, marque, prix, description, stock);
        metier.add(nouveauProduit);
    }

    private static void supprimerProduit(IMetier<Produit> metier, Scanner scanner) {
        System.out.print("Entrez l'ID du produit à supprimer : ");
        long id = scanner.nextLong();
        metier.delete(id);
    }
}