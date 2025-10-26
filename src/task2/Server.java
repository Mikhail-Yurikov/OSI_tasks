package task2;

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
                out.println("Write your name");
                String name = in.readLine();
                out.println("Are you child?");
                String areChild = in.readLine();
                if (areChild.equals("Yes")) {
                    String answer = String.format("Welcome to the kids area, %s! Let's play!", name);
                    out.println(answer);
                } else {
                    String answer = String.format("Welcome to the adult zone, %s! Have a good rest, or a good working day!", name);
                    out.println(answer);
                }
            } catch (IOException e) {
                System.err.println("Oшибка на стороне клиента " + e.getMessage());
            }
        } catch (IOException e) {
            System.err.println("Oшибка на стороне сервера " + e.getMessage());
        }
    }
}
