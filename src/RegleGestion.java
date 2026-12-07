import java.util.*;

public final class RegleGestion { // final pour pas qu'il y est de classe fille
    public static int MAX_Emprunts = 3;
    public static int DUREE_EMPRUNT = 21;

    private RegleGestion(){} //empeche l'appel au constructeur

    public static String genererIdentifiant(){
        UUID uuid= UUID.randomUUID();
        return uuid.toString();
    }
    
}