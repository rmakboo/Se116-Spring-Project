import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BaseFiniteStateMachine fsm = new BaseFiniteStateMachine();
        String text = "";
        while (fsm.isRunning()){
            text = fsm.getInput();
            fsm.commandChecker(fsm.inputModifier(text),text);
            //second parameter will be removed. inputModified method already splits the input from ';'.
        }

    }
}