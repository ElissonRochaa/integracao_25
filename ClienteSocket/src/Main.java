import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class Main {
    public static void main(String[] args) {
        String host = "localhost"; // 172.16.27.22
        int port = 12345;

        try(Socket socket = new Socket(host, port)) {
            System.out.println("Conectado ao Servidor");

            PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);

            String mensagem = "Cliente professor comunicando...";
            saida.println(mensagem);
            System.out.println("Mensagem enviada do Cliente Remoto" + mensagem);

            saida.close();
            socket.close();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}