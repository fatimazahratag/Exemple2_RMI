package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class PointAppliServer {
    public static void main(String[] args) {
        try {
            // 1) démarrage d’un registry RMI sur le port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // 2) création de l’implémentation et binding sous le nom "PointService"
            InterfacePoint service = new IPointImpl();
            registry.rebind("PointService", service);

            System.out.println(">> Serveur RMI démarré, service 'PointService' prêt.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
