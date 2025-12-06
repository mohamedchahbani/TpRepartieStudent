import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IntCentInch extends Remote {
    public double centToInch(double a)throws RemoteException;
    public double inchToCent(double a)throws RemoteException;
}
