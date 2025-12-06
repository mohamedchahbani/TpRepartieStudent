import java.io.Serializable;

public class Etudiant implements Serializable{
    int note1 , note2;
    String nom , prenom ;
    public Etudiant ( String nom , String prenom,int note1 , int note2 ){
        this.nom =nom;
        this.prenom=prenom;
        this.note1=note1;
        this.note2=note2;
    }
}
