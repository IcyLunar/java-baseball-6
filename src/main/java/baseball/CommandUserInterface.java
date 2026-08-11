package baseball;

import camp.nextstep.edu.missionutils.Console;

public class CommandUserInterface implements UserInterface{
    @Override
    public void print(String string) {
        System.out.println(string);
    }

    @Override
    public String input() {
        return Console.readLine();
    }
}
