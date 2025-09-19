import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class Main {
    public static void main(String[] args) {
        try {
            // Criando cliente HTTP
            HttpClient client = HttpClient.newHttpClient();

            // Criando a requisição GET
            HttpRequest request = HttpRequest.newBuilder()
                    // https://catfact.ninja/facts
                    // http://127.0.0.1:5000/minhanota // 172.16.27.22
                    .uri(new URI("http://127.0.0.1:5000/minhanota"))
                    .GET()
                    .build();

            // Enviando a requisição e recebendo resposta
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Imprimindo status e corpo da resposta
            System.out.println("Status: " + response.statusCode());
            System.out.println("Resposta JSON: " + response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
