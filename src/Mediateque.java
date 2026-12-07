import java.util.ArrayList;

public class Mediateque {
    private String nom;
    private String adresse;
    private ArrayList<Emprunt> listEmprunts;
    // relation inscrit et gere
    private ArrayList<Adherent> listAdherents;
    private ArrayList<Document> listDocuments;

    public Mediateque(String nom, String adresse) {
        this.nom = nom;
        this.adresse = adresse;

        this.listAdherents = new ArrayList<Adherent>();
        this.listDocuments = new ArrayList<Document>();
        this.listEmprunts = new ArrayList<Emprunt>();
    }

    public void ajouterDocument(Document document) {
        if (!this.listDocuments.contains(document)) {
            this.listDocuments.add(document);
            System.out.println("Ajout document" + document.getId());
        } else {
            System.out.println("Erreur doublon");
        }
    }

    public void inscrireAdherent(Adherent adherent) {
        if (!this.listAdherents.contains(adherent)) {
            this.listAdherents.add(adherent);
            System.out.println("Ajout adherent" + adherent.getId());
        } else {
            System.out.println("Erreur doublon");
        }
    }

    private int nbEmpruntsEnCours(Adherent adherent){
        int nbEnCours = 0;
        for (Emprunt emp : this.listEmprunts){
            Adherent a = emp.getAdherent();
            if(a.equals(adherent) && emp.enCours()){
                nbEnCours++;
            }
        }
        return nbEnCours;
    }

    public void enregistrerEmprunt(String IdAdherent, String idDocument){
        Adherent adherent = this.rechercherAdherent(IdAdherent);
        Document document = rechercherDocument(idDocument);

        if(adherent == null || document == null){
            System.out.println("Emprunt impossible");
        }
        else{
            if (document.estDisponible()){
                int nbEmprunt = this.nbEmpruntsEnCours(adherent);
                if(nbEmprunt < RegleGestion.MAX_Emprunts){
                    Emprunt emp = new Emprunt(adherent, document);
                    this.listEmprunts.add(emp);
                }
            }
            else{
                System.out.println("Not Disponible");
            }
        }     
    }

    public void enregistrerRetour(String idEmprunt) {
        rechercherEmprunt(idEmprunt).enregistrerRetour();

    }

    public void AfficherDocumentDisponible() {

    }

    public void AfficherAdherents() {

    }

    public void AfficherEmprunts() {
        for (int e = 0; e < this.listEmprunts.size(); e++) {
            System.out.println();
        }
    }

    private Document rechercherDocument(String idDocument) {
        Document retour = null;
        if (idDocument != null) {
            int position = 0;
            boolean fini = false;
            while (position < this.listDocuments.size() && !fini) {
                String id = this.listDocuments.get(position).getId();
                if (idDocument.equals(id)) {
                    fini = true;
                    retour = this.listDocuments.get(position);
                }
                position++;
            }
        }
        return retour;
    }

    private Adherent rechercherAdherent(String idAdherent) {
        Adherent retour = null;
        if (idAdherent != null) {
            int position = 0;
            boolean fini = false;
            while (position < this.listAdherents.size() && !fini) {
                String id = this.listAdherents.get(position).getId();
                if (idAdherent.equals(id)) {
                    fini = true;
                    retour = this.listAdherents.get(position);
                }
                position++;
            }
        }
        return retour;

    }

    private Emprunt rechercherEmprunt(String id) {
        Emprunt retour = null;
        if (id != null) {
            int position = 0;
            boolean fini = false;
            while (position < this.listEmprunts.size() && !fini) {
                String idEmprunt = this.listEmprunts.get(position).getId();
                if (id.equals(idEmprunt)) {
                    fini = true;
                    retour = this.listEmprunts.get(position);
                }
                position++;
            }
        }
        return retour;

    }
     public String toString() {
        String str = "Nom: " + this.nom + ", Adresse: " + this.adresse;
        return str;


}