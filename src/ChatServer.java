import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ChatServer {
    public static List<DataOutputStream> clients = new ArrayList<>();

    public static void main(String[] args) {
        try {
            int port = Integer.parseInt(args[0]);
            ServerSocket serv = new ServerSocket(port);
            System.out.println("Serveur de chat en écoute...");

            while (true) {
                Socket client = serv.accept();
                System.out.println("Nouveau client connecté.");


                DataOutputStream outchan = new DataOutputStream(client.getOutputStream());
                clients.add(outchan);


                Thread t = new Thread(new ChatThread(client, outchan));
                t.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized void broadcast(String msg) {
        try {
            for (DataOutputStream out : clients) {
                out.writeBytes(msg + "\n");
            }
        } catch (Exception e) {
            System.out.println("Erreur broadcast.");
        }
    }

}
