import Screen.StartScreen;
import client.ApiClient;
import client.RealApiClient;
import context.AppContext;

public class Main {
    public static void main(String[] args){
        ApiClient apiClient = new RealApiClient();
        AppContext context = new AppContext(apiClient, System.in);
        StartScreen startScreen = new StartScreen(context);
        startScreen.greeting();
        startScreen.init();



    }

}
