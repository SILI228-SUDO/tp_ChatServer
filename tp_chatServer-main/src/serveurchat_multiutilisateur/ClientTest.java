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

/**
 *
 * @author User
 */
public class ClientTest {
     public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 1810);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println("Hello, je suis etudiante !");
            out.println("Hello, je suis codeuse !");
            out.println("Hello ,je suis developpeuse web!");

            String response = in.readLine();
            System.out.println("Réponse reçue : " + response);

        } catch (IOException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
    }

}
