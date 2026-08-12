package baseball;

public class Application {
    public static void main(String[] args) {
        UserInterface commandUserInterface = new CommandUserInterface();
        BaseballGameController baseballGameController = new BaseballGameController(commandUserInterface);
        baseballGameController.run();
    }
}
