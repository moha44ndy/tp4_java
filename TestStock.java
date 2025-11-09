public class TestStock {
    public static void main(String[] args) {
        System.out.println("GESTION DE STOCK D'ORDINATEURS");
        System.out.println("==============================\n");

        Stock stock = new Stock(10);

        Ordinateur ord1 = new Ordinateur("Dell", "XPS 13", "Intel Core i7", 16, 512);
        Ordinateur ord2 = new Ordinateur("HP", "Pavilion", "AMD Ryzen 5", 8, 256);
        Ordinateur ord3 = new Ordinateur("Lenovo", "ThinkPad", "Intel Core i5", 16, 1024);

        System.out.println("Ajout des ordinateurs au stock :");
        stock.ajouterOrdinateur(ord1);
        stock.ajouterOrdinateur(ord2);
        stock.ajouterOrdinateur(ord3);
        System.out.println();

        System.out.println("Affichage du stock :");
        stock.afficherStock();
        System.out.println();

        System.out.println("Recherche d'un ordinateur (Dell, XPS 13) :");
        Ordinateur ordTrouve = stock.rechercherOrdinateur("Dell", "XPS 13");
        if (ordTrouve != null) {
            System.out.println("Ordinateur trouve !");
            ordTrouve.afficherInfos();
        } else {
            System.out.println("Ordinateur non trouve.");
        }
        System.out.println();

        System.out.println("Recherche d'un ordinateur inexistant (Sony, VAIO) :");
        Ordinateur ordNonTrouve = stock.rechercherOrdinateur("Sony", "VAIO");
        if (ordNonTrouve != null) {
            System.out.println("Ordinateur trouve !");
            ordNonTrouve.afficherInfos();
        } else {
            System.out.println("Ordinateur non trouve.");
        }
        System.out.println();

        System.out.println("Suppression d'un ordinateur (HP, Pavilion) :");
        stock.supprimerOrdinateur("HP", "Pavilion");
        System.out.println();

        System.out.println("Affichage du stock apres suppression :");
        stock.afficherStock();
    }
}

