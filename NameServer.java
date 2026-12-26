import java.io.*;
import java.net.*;
import java.util.HashMap;

public class NameServer {
    public static void main(String[] args) throws IOException {
        // Logical name -> physical address
        HashMap<String, String> names = new HashMap<>();
        names.put("FileServer", "192.168.1.10:5001");
        names.put("PrintServer", "192.168.1.11:5002");
        names.put("MailServer", "192.168.1.12:5003");

        try (ServerSocket server = new ServerSocket(6000)) {
            System.out.println("NameServer is running on port 6000...");
            while (true) {
                try (Socket socket = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                    String name = in.readLine();
                    String address = names.getOrDefault(name, "NOT FOUND");
                    System.out.println("Request: " + name + " -> " + address);
                    out.println(address);
                } catch (IOException e) {
                    System.out.println("Client error: " + e.getMessage());
                }
            }
        }
    }
}
