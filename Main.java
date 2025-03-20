

public class Main {
    public static void main(String[] args) {
        BaseFiniteStateMachine fsm = new BaseFiniteStateMachine();
        String text = "";
        while (fsm.isRunning()){
            text = fsm.getInput();
            fsm.commandChecker(fsm.inputModifier(text));

        }

    }
}