package client;

public interface ApiClient {
    String get(String url) throws Exception;
    String post(String url, String jsonBody) throws Exception;
}
