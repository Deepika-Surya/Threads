import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class GitHub_VirtualThread implements  Runnable{
    private final int threadNumber;

    public GitHub_VirtualThread(int threadNumber){
        this.threadNumber = threadNumber;
    }
    @Override
    public void run() {
        try {
            String apiUrl = "https://api.github.com/search/users?q=revanth";
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();
            BufferedReader reader;

            if (responseCode == 200) {
                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            } else {
                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
            }

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();
            System.out.println("Virtual Thread " + threadNumber + " Response code: " + responseCode);
        } catch (Exception e) {
            System.out.println("Virtual Thread " + threadNumber + " - Error: " + e.getMessage());
        }
    }
}
