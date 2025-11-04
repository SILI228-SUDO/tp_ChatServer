/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package serveurchat_multiutilisateur;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author User
 */
public class Client {
    private static Set<ClientHandler> clients = Collections.synchronizedSet(new HashSet<>());

    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 1810;

    public static void main(String[] args) {
        try (
                Socket socket = new Socket(SERVER_IP, SERVER_PORT); BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream())); PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            System.out.println("Connecté au serveur de chat.");

            // Thread pour recevoir les messages du serveur
            Thread receiveThread = new Thread(() -> {
                String response;
                try {
                    while ((response = in.readLine()) != null) {
                        System.out.println(response);
                    }
                } catch (IOException e) {
                    System.err.println("Déconnecté du serveur.");
                }
            });
            receiveThread.start();

            // Envoi des messages
            String message;
            while ((message = input.readLine()) != null) {
                out.println(message);
                System.out.println("Moi : " + message);

                // Si l'utilisateur tape /quit, on ferme la connexion
                if (message.equalsIgnoreCase("/quit")) {
                    System.out.println("Déconnexion demandée...");
                    socket.close();
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());
        }
    }

    static void remove(ClientHandler aThis) {
        synchronized (clients) {
            clients.remove(aThis);
            System.out.println("Client supprimé. Nombre de clients restants : " + clients.size());
        }
    }
}
