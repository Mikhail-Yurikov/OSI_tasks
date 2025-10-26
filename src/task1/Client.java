package task1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String serverIP = "Localhost";
        int serverPort = 8089;
        try (Socket clientSocket = new Socket(serverIP, serverPort)) {
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String name = "Misha";
            out.println(name);
            String responce = in.readLine();
            System.out.println(responce);
        } catch (IOException e) {
            System.err.println("Ошибка при подключении к серверу! " + e.getStackTrace());
        }
    }
}

