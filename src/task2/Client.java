package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String serverIP = "netology.homework";
        int serverPort = 8089;
        try (Socket clientSocket = new Socket(serverIP, serverPort)) {
            Scanner sc = new Scanner(System.in);
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String serverAsk1 = in.readLine();
            System.out.println(serverAsk1);
            String name = sc.nextLine();
            out.println(name);
            String serverAsk2 = in.readLine();
            System.out.println(serverAsk2);
            String answer = sc.nextLine();
            out.println(answer);
            String responce = in.readLine();
            System.out.println(responce);
        } catch (IOException e) {
            System.err.println("Ошибка при подключении к серверу! " + e.getMessage());
        }
    }
}
