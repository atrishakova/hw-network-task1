import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8080;

        try(ServerSocket serverSocket = new ServerSocket(port)){
            while(true) {
                try(Socket clientSocket = serverSocket.accept()){
                    System.out.println("New connect");

                    String clientIP = clientSocket.getInetAddress().getHostAddress();
                    int clientPort = clientSocket.getPort();

                    System.out.printf("Client IP: %s\n", clientIP);
                    System.out.printf("Client Port: %d\n", clientPort);

                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

                    String clientMessage = in.readLine();
                    System.out.printf("Message: %s\n", clientMessage);
                } catch (IOException e) {
                    System.err.println("Ошибка при работе с клиентом: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка работы сервера: " + e.getMessage());
        }
    }
}
