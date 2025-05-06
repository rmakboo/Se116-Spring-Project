import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) throws IOException {

        String version = "1.0";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy, HH:mm");
        String dateTime = LocalDateTime.now().format(formatter);

        System.out.println("FSM DESIGNER " + version + " " + dateTime);
        BaseFiniteStateMachine fsm = new BaseFiniteStateMachine();
        String text = "";
        while (fsm.isRunning()) {
            String rawInput = fsm.getInput().trim(); // kullanıcının yazdığı şey
            String[] commandArrList = fsm.inputModifier(rawInput);
            String command =commandArrList[0];

            fsm.commandChecker(new String[]{command}, command,-1); //  burada originalCommand = command


        }


    }
}
