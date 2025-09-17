import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class StringClient {
    public static void main(String[] args) {
        try {
            String host = "169.254.188.157"; // Replace with server IP
            Registry registry = LocateRegistry.getRegistry(host, 1099);
            StringService stub = (StringService) registry.lookup("StringService");

            String text = "hello fedora";

            System.out.println("Original: " + text);
            System.out.println("Uppercase: " + stub.toUpperCase(text));
            System.out.println("Reversed: " + stub.reverse(text));
            System.out.println("Length: " + stub.getLength(text));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
