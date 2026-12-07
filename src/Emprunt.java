import java.time.LocalDate;

public class Emprunt{
    private String id;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    private StatutEmprunt statut;
    //Assos Emprunt
    private Document document;
    private Adherent adherent;

    public enum StatutEmprunt {
    EN_COURS,
    TERMINE;
    }

    public Emprunt(Adherent adherent, Document document){
        this.dateEmprunt = LocalDate.now();
        this.dateRetourPrevue = this.dateEmprunt.plusDays(RegleGestion.DUREE_EMPRUNT);
        this.id = RegleGestion.genererIdentifiant();
        this.dateRetourEffective = null;
        this.statut = StatutEmprunt.EN_COURS; 
        this.adherent=adherent;
        this.document=document;
    }
    
    public boolean enCours(){
        return (this.statut==StatutEmprunt.EN_COURS);

    }

    public void enregistrerRetour(){
        this.dateRetourEffective = LocalDate.now();
        this.statut = StatutEmprunt.TERMINE;
        this.document.retourner();
    }

    public void afficheDetails(){
        System.out.println(toString());
    }

    public String getId(){
        return this.id;
    }

    public Adherent getAdherent(){
        return this.adherent;
    }

    @Override 
    public String toString(){
        String str = "Id: " + this.id + ", Document: " + this.document.getId() + ", Adhérent: " + this.adherent.getId() + ", Date d'emprunt: " + this.dateEmprunt + ", Date de retourPrevue: " + this.dateRetourPrevue + ", Date de retour Effective: " + this.dateRetourEffective + ", Statut: " + this.statut;
        return str;

    }

    @Override
    public boolean equals(Object o){
        if(o==null){
            return false;
        }
        else{
            if (o == this){
                return true;
            }
            else{
                if (!(o instanceof Emprunt)){
                    return false;
                }
                else{
                    Emprunt tmp = (Emprunt)o;
                    return tmp.getId().equals(this.getId());
                }
            }
        }
    }

    @Override 
    public int hashCode(){
        return this.id.hashCode();
    }
    
}

