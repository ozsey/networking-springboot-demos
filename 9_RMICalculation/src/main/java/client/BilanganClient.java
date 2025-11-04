package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

import interfaceku.BilanganInterfaceku;

public class BilanganClient {
    public static void main(String[] args) throws RemoteException, NotBoundException, MalformedURLException, IOException{
        String hasil = "";

        //membuat inputan
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        int bilangan;

        //menghubungkan ke server
        BilanganInterfaceku bi = (BilanganInterfaceku) Naming.lookup("rmi://127.0.0.1/cek-bilangan");
        System.out.println("Client terhubung");

        System.out.println("Masukan 1 bilangan :");
        bilangan = Integer.parseInt(input.readLine());

        String hw = bi.helloWorld();
        System.out.println(hw);

        hasil = bi.cekBilangan(bilangan);
        System.out.println(hasil);


    }
}
