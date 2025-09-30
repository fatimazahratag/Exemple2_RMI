package rmi;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import metier.Point;

public class IPointImpl extends UnicastRemoteObject implements InterfacePoint {
    private static final long serialVersionUID = 1L;

    public IPointImpl() throws RemoteException {
        super();
    }

    @Override
    public Point deplacePoint(Point p, int dx, int dy) throws RemoteException {
        // on crée une copie pour ne pas modifier l’original côté client
        Point copie = new Point(p.getX(), p.getY());
        copie.translate(dx, dy);
        System.out.printf("Serveur : déplacement de %s de (%d, %d) → %s%n",
                          p, dx, dy, copie);
        return copie;
    }
}
