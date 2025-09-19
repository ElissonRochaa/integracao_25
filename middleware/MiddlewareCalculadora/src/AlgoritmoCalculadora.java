import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class AlgoritmoCalculadora implements CalculadoraInterface {

    @Override
    public int soma(int x, int y) {
        int valor = -1;

        try {

            System.out.println("Metodo SOMA");
            Socket s = new Socket("localhost", 1234);
            System.out.println("Cliente - Apos conexao");

            DataOutputStream dos = new DataOutputStream(s.getOutputStream());

            dos.writeInt(x);
            dos.writeInt(y);


            DataInputStream dis = new DataInputStream(s.getInputStream());

            valor = dis.readInt();
            System.out.println("Cliente - Recebeu valor = " + valor);

            s.close();

        } catch (Exception e) {
            valor = x + y;
        }

        return valor;
    }

    @Override
    public int sub(int x, int y) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int mult(int x, int y) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int div(int x, int y) {
        // TODO Auto-generated method stub
        return 0;
    }

}
