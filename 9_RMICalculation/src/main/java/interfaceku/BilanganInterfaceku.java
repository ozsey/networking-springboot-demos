package interfaceku;
import java.rmi.Remote;
import java.rmi.RemoteException;


public interface BilanganInterfaceku extends Remote{
    public String helloWorld() throws RemoteException;
    public String cekBilangan(int x) throws RemoteException;
}
