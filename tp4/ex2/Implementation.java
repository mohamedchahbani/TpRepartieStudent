import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class Implementation extends UnicastRemoteObject implements EtudiantInterface{

    List<Etudiant> l = new ArrayList<>();
    protected Implementation() throws RemoteException {
        super();
    }

    @Override
    public void ajouterEtudiant(Etudiant e) throws RemoteException {
        try {
            l.add(e);
        } catch (Exception e1) {
        }
    }

    @Override
    public double moyenneEtudiant(int id) throws RemoteException {
        try {
            Etudiant e1 = null ;
            for(Etudiant e : l){
                if (e.id == id) {
                    e1=e;
                }
            }
            Double a = (double) -1;
            if (e1 !=null) {
                a = (e1.note1 +e1.note2)/2.0;   
            }
            return a;
        } catch (Exception e) {
            return (Double) null;
        }
    }

    @Override
    public double bestMoyenne() throws RemoteException {
        try {
            double moy =0;
            for(Etudiant e : l){
                double moy1=(e.note1 +e.note2)/2.0;
                if (moy1 >moy) {
                    moy = moy1;
                }
            }
            return moy;
            
        } catch (Exception e) {
            return (Double) null;
        }
    }
    
}
