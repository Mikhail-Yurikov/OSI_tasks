package task1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8089;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            try (Socket clientSocket = serverSocket.accept()) {
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                String name = in.readLine();
                String answer = String.format("Hi %s, your port is %d", name, clientSocket.getPort());
                out.println(answer);
            } catch (IOException e) {
                System.err.println("Oшибка на стороне клиента " + e.getMessage());
            }
        } catch (IOException e) {
            System.err.println("Oшибка на стороне сервера " + e.getMessage());
        }
    }
}
