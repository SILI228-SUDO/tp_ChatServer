/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package serveurchat_multiutilisateur;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author User
 */
;



public class ChatServer {
    public static void main(String[] args) {
        int port = 1810;

        if (!isPortAvailable(port)) {
            System.err.println("Erreur : le port " + port + " est déjà utilisé.");
            return;
        }
        
        if (!isPortAvailable(port)) {
            System.err.println("Erreur : le port " + port + " est déjà utilisé.");
            return;
}
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur démarré sur le port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                // Gère le client ici (thread, etc.)
            }

        } catch (IOException e) {
            System.err.println("Erreur lors du démarrage du serveur : " + e.getMessage());
        }
    }

    // Méthode pour vérifier si le port est libre
    public static boolean isPortAvailable(int port) {
        try (ServerSocket testSocket = new ServerSocket(port)) {
            testSocket.setReuseAddress(true);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    static void supprimerClient(ClientHandler aThis) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void afficherClientsConnectés() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}



            
           


