import java.util.ArrayList;

public class Document {
    private String id;
    private String titre;
    private int anneePublication;
    private boolean disponible;

    private ArrayList<Emprunt> listEmprunts;

    public Document(String titre, int anneePublication){
        this.id=RegleGestion.genererIdentifiant();
        this.titre=titre;
        this.anneePublication=anneePublication;
        this.disponible=true;

        this.listEmprunts = new ArrayList<Emprunt>();
    }
    
    public void afficherDetail(){
        System.out.println(toString());

    }

    public boolean emprunter(){
        if(this.disponible){
            this.disponible=false;
            return true;
        }
        return false;
    }

    public void retourner(){
        this.disponible=true;
    }

    public String getId(){
        return this.id;
    }

    public String getTitre(){
        return this.titre;
    }

    public boolean estDisponible(){
        return this.disponible;
    }

    @Override 
    public String toString(){
        String str = "Id: " + this.id + ", Titre: " + this.titre +  ", Année: " + this.anneePublication;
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
                if (!(o instanceof Document)){
                    return false;
                }
                else{
                    Document doc = (Document)o;
                    return doc.getId().equals(this.getId());
                }
            }
        }
    }

    @Override 
    public int hashCode(){
        return this.id.hashCode();
    }
    
}
