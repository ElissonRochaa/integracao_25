import java.io.FileInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;


public class Servidor {

    public static void main(String[] args) {
        ServerSocket s = null;
        try {
            s = new ServerSocket(1234);

        } catch (Exception e) {
            e.printStackTrace();
        }


        while(true) {
            try {
                System.out.println("Servidor Iniciado...");
                Socket conexao = s.accept();
                ThreadConexao t = new ThreadConexao(conexao);
                t.start();


            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
