import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Implementation extends UnicastRemoteObject implements IntCentInch {

    protected Implementation() throws RemoteException {
        super();
    }

    @Override
    public double centToInch(double a) throws RemoteException {
        return a *2.54;    }

    @Override
    public double inchToCent(double a) throws RemoteException {
        return a/2.54;
    }
    
}
