import java.rmi.Remote;
import java.rmi.RemoteException;

public interface StringService extends Remote {
    String toUpperCase(String input) throws RemoteException;
    String reverse(String input) throws RemoteException;
    int getLength(String input) throws RemoteException;
}
