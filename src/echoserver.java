/*import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class echoserver {
    public static void main(String args[]) {
        try {
            int port = Integer.parseInt(args[0]);
            ServerSocket serv = new ServerSocket(port);

            while (true) {
                Socket client = serv.accept();

                BufferedReader inchan = new BufferedReader(
                        new InputStreamReader(client.getInputStream()));

                DataOutputStream outchan = new DataOutputStream(
                        client.getOutputStream());

                while (true) {
                    String command = inchan.readLine();
                    if (command.equals("")) {
                        System.out.println("Fin.");
                        break;
                    }
                    outchan.writeChars(command);
                }
            }
        } catch (Throwable t) {
            t.printStackTrace(System.err);
        }
    }
}
*/