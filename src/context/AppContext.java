package context;

import client.ApiClient;

import java.io.InputStream;

public class AppContext {
    public final ApiClient apiClient;
    public final InputStream inputStream;

    public AppContext(ApiClient apiClient, InputStream inputStream) {
        this.apiClient = apiClient;
        this.inputStream = inputStream;
    }
}
