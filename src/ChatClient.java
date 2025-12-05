import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class ChatClient {
    public static void main(String[] args) {
        try {

            Socket sock = new Socket(args[0], Integer.parseInt(args[1]));

            BufferedReader inchan = new BufferedReader(
                    new InputStreamReader(sock.getInputStream()));

            BufferedReader clavier = new BufferedReader(
                    new InputStreamReader(System.in));

            DataOutputStream outchan = new DataOutputStream(
                    sock.getOutputStream());

            System.out.println("Connecté au chat.");
            Thread ecoute = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = inchan.readLine()) != null) {
                        System.out.println("\n" + msg);
                        System.out.print("> ");
                    }
                } catch (Exception e) {

                }
            });
            ecoute.start();
            while (true) {
                System.out.print("> ");
                String txt = clavier.readLine();
                outchan.writeBytes(txt + "\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
