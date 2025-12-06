import java.io.Serializable;

public class Etudiant implements Serializable{
    int id; 
    String nom ;
    String prenom ;
    double note1 ;
    double note2 ;

    public Etudiant(int id, String nom, String prenom, double note1, double note2) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.note1 = note1;
        this.note2 = note2;
    }

    
}
