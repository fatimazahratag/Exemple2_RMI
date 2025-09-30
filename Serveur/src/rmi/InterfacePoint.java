package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import metier.Point;

public interface InterfacePoint extends Remote {
    /**
     * Renvoie un nouveau Point correspondant à p déplacé de (dx,dy).
     */
    Point deplacePoint(Point p, int dx, int dy) throws RemoteException;
}
