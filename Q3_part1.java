import java.io.*;
import java.net.*;

public class Q3_part1{
    public static void main(String[] args) {
        System.out.println("Run either TCP Server or TCP Client");
    }
}

class TcpServer {
    public static void main(String[] args) {
        ServerSocket ss = null;
        Socket s = null;
        try {
            ss = new ServerSocket(5000);
            System.out.println("Server starting....");

            s = ss.accept();
            System.out.println("Client connect");

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String msg = in.readLine();
            System.out.println("Received: " + msg);

            String reply = msg.toUpperCase();
            out.println(reply);

        } catch (IOException e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (s != null) s.close();
                if (ss != null) ss.close();
            } catch (IOException e) {
                System.out.println("Error closing resources: " + e);
            }
        }
    }
}

class TcpClient {
    public static void main(String[] args) {
        Socket s = null;
        try {
            s = new Socket("localhost", 5000);

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String sanskarsingh = "Hello from Vivek Shukla";
            out.println(sanskarsingh);

            String reply = in.readLine();
            System.out.println("Server reply: " + reply);

        } catch (IOException e) {
            System.out.println("Error: " + e);
        } finally {
            try {
                if (s != null) s.close();
            } catch (IOException e) {
                System.out.println("Error closing socket: " + e);
            }
        }
    }
}
