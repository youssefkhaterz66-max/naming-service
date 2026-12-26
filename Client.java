import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);

        while (true) {
            System.out.print("Enter server name (or exit): ");
            String name = keyboard.nextLine().trim();
            if (name.equalsIgnoreCase("exit")) break;

            // The client only needs to know the NameServer address
            try (Socket socket = new Socket("localhost", 6000);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                out.println(name);
                System.out.println("Address: " + in.readLine());
            }
        }
        keyboard.close();
    }
}
