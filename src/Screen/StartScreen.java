package Screen;

import context.AppContext;
import helper.GlobalCommandHelper;

import java.util.Scanner;

public class StartScreen {
    private Scanner scanner;
    private String userInput;
    private final AppContext context;
    public StartScreen(AppContext context){
        this.context = context;
        this.scanner = new Scanner(context.inputStream);
    }

    public void greeting(){
        System.out.println("Welcome to i am sober");
        System.out.println("You can always exit app by pressing 'e' or cancel current action by pressing 'c'");
    }

    public void askForOption(){
        System.out.println("Choose your option");
        System.out.println("1. Register");
        System.out.println("2. Login");
        userInput = scanner.nextLine();

    }

    public void checkOption(){
        if (GlobalCommandHelper.isExitCommand(userInput)){
            System.out.println("Goodbye");
            System.exit(0);

        }
        switch (userInput) {
            case "1" -> {
                System.out.println("Register");
                RegisterScreen registerScreen = new RegisterScreen(context);
                registerScreen.init();
            }
            case "2" -> {
                System.out.println("Login");

            }
            default -> {
                System.out.println("Wrong character. Try again");
                init();
            }
        }

    }
    public void init(){
        askForOption();
        checkOption();

    }
    
    
}
