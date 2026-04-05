import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String serverIP = "localhost";

        int serverPort = 8080;

        try(Socket socket = new Socket(serverIP, serverPort)) {
            System.out.println("Successful connect!");

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println("Hello! My name is Alexandra T.");
        } catch (IOException e) {
            System.err.println("Ошибка подключения к серверу.");
        }
    }
}
