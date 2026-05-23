import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        if (args.length != 2 || !"github-activity".equals(args[0])) {
            System.out.println("Invalid input. Expected github-activity <username>");
            return;
        }

        var userName = args[1];
        var url = "https://api.github.com/users/" + userName + "/events";

        var request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        var httpClient = HttpClient.newHttpClient();
        var response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            System.err.println(response.body());
            return;
        }

        System.out.println(response.body());
        httpClient.close();
    }
}