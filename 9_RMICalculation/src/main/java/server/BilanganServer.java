package server;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import implementasi.BilanganImplementasi;

public class BilanganServer {
    public static void main (String[] args) throws RemoteException, NotBoundException{
        Registry reg = LocateRegistry.createRegistry(271);
        BilanganImplementasi bi = new BilanganImplementasi();
        reg.rebind("cek-bilangan", bi);
        System.out.println("Server Berjalan...");
    }
}