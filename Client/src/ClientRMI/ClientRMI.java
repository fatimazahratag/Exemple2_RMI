package ClientRMI;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;
import metier.Point;
import rmi.InterfacePoint;

public class ClientRMI {
    public static void main(String[] args) {
        String host = (args.length > 0) ? args[0] : "localhost";
        try {
            // 1) Connexion au o du serveur RMI
            Registry registry = LocateRegistry.getRegistry(host, 1099);

            // 2) Recherche du service enregistré sous le nom "PointService"
            InterfacePoint service = (InterfacePoint) registry.lookup("PointService");

            // 3) Interaction avec l’utilisateur
            Scanner sc = new Scanner(System.in);
            System.out.print("x initial = "); double x = sc.nextDouble();
            System.out.print("y initial = "); double y = sc.nextDouble();
            Point p = new Point(x, y);

            System.out.print("dx = "); int dx = sc.nextInt();
            System.out.print("dy = "); int dy = sc.nextInt();

            // 4) Appel distant
            Point moved = service.deplacePoint(p, dx, dy);

            // 5) Affichage du résultat
            System.out.println("→ Point déplacé : " + moved);

            sc.close();
        } catch (Exception e) {
            System.err.println("Erreur dans le client : " + e);
            e.printStackTrace();
        }
    }
}
