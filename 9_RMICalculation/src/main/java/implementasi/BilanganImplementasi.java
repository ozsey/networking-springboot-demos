package implementasi;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import interfaceku.BilanganInterfaceku;


public class BilanganImplementasi extends UnicastRemoteObject implements BilanganInterfaceku{

    public BilanganImplementasi() throws RemoteException {
        super();
        //TODO Auto-generated constructor stub
    }

    @Override
    public String cekBilangan(int x) throws RemoteException {
        // TODO Auto-generated method stub
        if(x%2 == 0) return "Bilangan Genap";
        else return "Bilangan Ganjil";
    }

    @Override
    public String helloWorld() throws RemoteException {
        // TODO Auto-generated method stub
        return "Hello World!";
    }
    
}