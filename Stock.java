public class Stock {
    private Ordinateur[] ordinateurs;
    private int nbOrdinateurs;

    public Stock(int capaciteMax) {
        ordinateurs = new Ordinateur[capaciteMax];
        nbOrdinateurs = 0;
    }

    public void ajouterOrdinateur(Ordinateur o) {
        if (nbOrdinateurs < ordinateurs.length) {
            ordinateurs[nbOrdinateurs] = o;
            nbOrdinateurs++;
            System.out.println("Ordinateur ajoute avec succes !");
        } else {
            System.out.println("Erreur : Le stock est plein !");
        }
    }

    public void afficherStock() {
        if (nbOrdinateurs == 0) {
            System.out.println("Le stock est vide.");
        } else {
            System.out.println("Liste des ordinateurs dans le stock :");
            for (int i = 0; i < nbOrdinateurs; i++) {
                System.out.println((i + 1) + ". " + ordinateurs[i].toString());
            }
        }
    }

    public Ordinateur rechercherOrdinateur(String marque, String modele) {
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (ordinateurs[i].getMarque().equals(marque) && 
                ordinateurs[i].getModele().equals(modele)) {
                return ordinateurs[i];
            }
        }
        return null;
    }

    public void supprimerOrdinateur(String marque, String modele) {
        int index = -1;
        for (int i = 0; i < nbOrdinateurs; i++) {
            if (ordinateurs[i].getMarque().equals(marque) && 
                ordinateurs[i].getModele().equals(modele)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            for (int i = index; i < nbOrdinateurs - 1; i++) {
                ordinateurs[i] = ordinateurs[i + 1];
            }
            nbOrdinateurs--;
            System.out.println("Ordinateur supprime avec succes !");
        } else {
            System.out.println("Ordinateur non trouve dans le stock.");
        }
    }
}

