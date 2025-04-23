mport java.io.IOException;

public static void main(String[] args) {
    BaseFiniteStateMachine fsm = new BaseFiniteStateMachine();

    while (fsm.isRunning()) {
        String text = fsm.getInput();
        String[] commands = fsm.inputModifier(text);
        for (String cmd : commands) {
            try {
                fsm.commandChecker(new String[]{cmd}, text);
            } catch (IOException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
