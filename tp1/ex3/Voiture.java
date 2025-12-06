import java.io.Serializable;

public class Voiture implements Serializable{
    String marque ;
    float prixAchat;
    int km;
    float prixVente;

    public Voiture(String marque ,float prixAchat,int km  ,float prixVente){
        this.marque=marque;
        this.prixAchat=prixAchat;
        this.km=km;
        this.prixVente=prixVente;
    }
    public Voiture(String marque ,float prixAchat,int km ){
        this.marque=marque;
        this.prixAchat=prixAchat;
        this.km=km;

    }
    @Override
    public String toString(){
        return "Marque : "+marque +" prixAchat : "+prixAchat+" km : "+km+" prixVente : "+prixVente;
    }
}
