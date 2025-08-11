package Screen;

import client.ApiClient;
import context.AppContext;
import global.Global;
import helper.GlobalCommandHelper;

import java.io.InputStream;
import java.util.Scanner;

public class RegisterScreen {
    private final AppContext context;
    private Scanner scanner;
    private String login;
    private String userInput;
    private String password;

    public RegisterScreen(AppContext context){
        this.context = context;
        this.scanner = new Scanner(context.inputStream);
    }

    private void getLoginFromUser(){
        System.out.println("Enter your login");
        userInput = scanner.nextLine();
        if (GlobalCommandHelper.isExitCommand(userInput)){
            System.out.println("Goodbye");
            System.exit(0);
        }
        login = userInput;


    }

    private void getPasswordFromUser(){
        System.out.println("Enter your password");
        userInput = scanner.nextLine();
        if (GlobalCommandHelper.isExitCommand(userInput)){
            System.out.println("Goodbye");
            System.exit(0);
        }
        password = userInput;
    }

    private void confirmPassword(){
        System.out.println("Confirm your password");
        userInput = scanner.nextLine();
        if (GlobalCommandHelper.isExitCommand(userInput)){
            System.out.println("Goodbye");
            System.exit(0);
        }
        if (userInput.equals(password)){
            System.out.println("Data are correct");
            sendDataToApi();
        }
        else{
            System.out.println("Data are incorrect");
            login = null;
            password = null;
            init();
        }


    }
    public void init(){
        getLoginFromUser();
        getPasswordFromUser();
        confirmPassword();
    }

    private void sendDataToApi(){
        String json = String.format("""
    {
      "username": "%s",
      "password": "%s"
    }
    """, login, password);
        try {
            String response = context.apiClient.post(Global.registerUrl, json);
            System.out.println("Response from API: " + response);
        } catch (Exception e) {
            System.out.println("API call failed: " + e.getMessage());
        }
    }
}
