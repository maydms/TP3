import java.util.ArrayList;

public class Adherent{
    private String id;
    private String nom;
    private String prenom;
    private String email;

    private ArrayList<Emprunt> listEmprunts;

    public Adherent(String nom, String prenom, String email){
        this.nom=nom;
        this.prenom=prenom;
        this.email=email;
        this.id=RegleGestion.genererIdentifiant();

        this.listEmprunts = new ArrayList<Emprunt>();

    }

    public void afficherInformation(){
        System.out.println(this.toString());
    }

    public String getId(){
        return this.id;

    }

    @Override 
    public String toString(){
        String str = "id: " + this.id + ", Nom: " + this.nom + ", Prénom: " + this.prenom + ", Email: " + this.email;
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
                if (!(o instanceof Adherent)){
                    return false;
                }
                else{
                    Adherent ad = (Adherent)o;
                    return ad.getId().equals(this.getId());
                }
            }
        }
    }

    @Override 
    public int hashCode(){
        return this.id.hashCode();
    }

}