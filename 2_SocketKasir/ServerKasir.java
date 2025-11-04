import java.net.Socket;
import java.net.ServerSocket;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintWriter;

public class ServerKasir {

    public static void main(String[] args) {
        Socket s;
        ServerSocket ss;
        DataInputStream input;
        String pesan = "";
        String pesan2 = "";

        try {
            ss = new ServerSocket(212);
            System.out.println("Server Siap...");

            s = ss.accept();
            System.out.println("Ada client...");
            PrintWriter pw = new PrintWriter(s.getOutputStream());

            //MENERIMA PESAN DARI CLIENT
            input = new DataInputStream(s.getInputStream());
            pesan = input.readLine();
            System.out.println("Nama Barang: " + pesan);

            pesan2 = input.readLine();
            System.out.println("Jumlah Barang: " + pesan2);

            //CONTOH PROSES PERHITUNGAN
            double jumlah = Double.parseDouble(pesan2);
            double totalbayar = jumlah * 1000;

            System.out.println("Total " + totalbayar);

            //MENGIRIM BALIK PESAN KE CLIENT
            pw.print("Total " + totalbayar);
            pw.flush();

            input.close();
            s.close();
            ss.close();

        } catch (Exception e) {
        }
    }
}
