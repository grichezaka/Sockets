import java.io.*;
import java.net.*;

public class MultiServer {
    public static void main(String args[]) {
        try {
            int port = Integer.parseInt(args[0]);
            ServerSocket serv = new ServerSocket(port);

            while (true) {
                Socket client = serv.accept();
                System.out.println("Nouveau client");
                Thread t = new Thread(new ClientThread(client));
                t.start();
            }
        } catch (Throwable t) {
            t.printStackTrace(System.err);
        }
    }
}

class ClientThread implements Runnable {
    private Socket client;

    public ClientThread(Socket c) {
        this.client = c;
    }

    @Override
    public void run() {
        try {
            BufferedReader inchan = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            DataOutputStream outchan = new DataOutputStream(
                    client.getOutputStream());

            while (true) {
                String command = inchan.readLine();
                if (command == null || command.equals("")) {
                    System.out.println("Fin client.");
                    break;
                }
                outchan.writeBytes(command + "\n");
            }

            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

