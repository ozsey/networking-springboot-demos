import java.net.Socket;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintStream;
import java.io.IOException;

public class ClientKasir {

    public static void main(String[] args) {
        Socket s = null;
        PrintStream output;
        BufferedReader pesan, pesan2;

        try {
            s = new Socket("127.0.0.1", 212);
            output = new PrintStream(s.getOutputStream());


            //MEMBUAT INPUTAN
     pesan = new BufferedReader(new InputStreamReader(System.in));
            pesan2 = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Nama Barang: ");
            output.println(pesan.readLine());

            System.out.print("Jumlah Barang: ");
            output.println(pesan2.readLine());

            //MENAMPILKAN OUTPUT DARI SERVER
            InputStreamReader input
                    = new InputStreamReader(s.getInputStream());
            BufferedReader br = new BufferedReader(input);
            String hasil = br.readLine();
            System.out.println("TOTAL BAYAR: " + hasil);

            output.close();
            s.close();
        } catch (Exception e) {
        }
    }
}
