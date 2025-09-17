import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class StringServiceImpl extends UnicastRemoteObject implements StringService {

    public StringServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String toUpperCase(String input) throws RemoteException {
        return input.toUpperCase();
    }

    @Override
    public String reverse(String input) throws RemoteException {
        return new StringBuilder(input).reverse().toString();
    }

    @Override
    public int getLength(String input) throws RemoteException {
        return input.length();
    }
}
