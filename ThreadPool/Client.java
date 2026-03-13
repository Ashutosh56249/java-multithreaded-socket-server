import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 8010;

        try {
            Socket socket = new Socket(host, port);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String response = input.readLine();
            System.out.println("Server says: " + response);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
