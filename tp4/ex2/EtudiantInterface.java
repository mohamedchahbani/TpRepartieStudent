import java.rmi.Remote;
import java.rmi.RemoteException;

public interface EtudiantInterface extends Remote{
    public void ajouterEtudiant (Etudiant e)throws RemoteException;
    public double moyenneEtudiant (int id)throws RemoteException;
    public double bestMoyenne()throws RemoteException;
}
