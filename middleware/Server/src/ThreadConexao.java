import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;


public class ThreadConexao extends Thread {

    Socket conexao;
    public ThreadConexao(Socket conexaoParam) {
        conexao = conexaoParam;
    }

    public void run() {
        try {

            System.out.println("Conexao recebida...");

            DataInputStream dis = new DataInputStream(conexao.getInputStream());
            DataOutputStream dos = new DataOutputStream(conexao.getOutputStream());

            int c = 0;

            int x = dis.readInt();
            int y = dis.readInt();

//			while(c != -1) {
//				c = is.read();
//				System.out.print((char)c);
//			}

            dos.writeInt(x+y);

            System.out.println("Enviou RESPOSTA");


            //is.close();


        } catch (Exception e) {
            // TODO: handle exception
        }

    }

    public void fazAlgumaCoisa() {

    }

}
