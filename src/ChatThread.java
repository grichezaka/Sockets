import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class ChatThread implements Runnable {

    private Socket client;
    private DataOutputStream outchan;

    public ChatThread(Socket c, DataOutputStream out) {
        this.client = c;
        this.outchan = out;
    }

    @Override
    public void run() {
        try {
            BufferedReader inchan = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));

            String ligne;

            while ((ligne = inchan.readLine()) != null) {
                System.out.println("Message reçu : " + ligne);
                ChatServer.broadcast(ligne);

            }

            client.close();
        } catch (Exception e) {
            System.out.println("Client déconnecté.");
        }
    }
}


