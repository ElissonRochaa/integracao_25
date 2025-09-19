import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {

        int porta = 12345;

        try(ServerSocket serverSocket = new ServerSocket(porta)){
            while(true) {
                System.out.println("Servidor Ouvindo...");
                Socket cliente = serverSocket.accept();
                System.out.println("Cliente encontrado...");

                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));

                String mensagem = entrada.readLine();
                System.out.println("Mensagem recebida: " + mensagem);

                entrada.close();
                cliente.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}