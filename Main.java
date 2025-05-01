import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) throws IOException {

        String version = "0.1";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy, HH:mm");
        String dateTime = LocalDateTime.now().format(formatter);

        System.out.println("FSM DESIGNER " + version + " " + dateTime);
        BaseFiniteStateMachine fsm = new BaseFiniteStateMachine();
        String text = "";
        while (fsm.isRunning()){
            text = fsm.getInput();
            fsm.commandChecker(fsm.inputModifier(text),text);
            //second parameter will be removed. inputModified method already splits the input from ';'.
        }

    }
}