import java.util.*;

public class BaseFiniteStateMachine {
    private String[] acceptableCommands;
    private boolean running;
    private Set<Symbols> symbols = new HashSet<>();
    private Set<Transitions> transitions = new HashSet<>();
    private Set<States> states = new HashSet<>();


    public BaseFiniteStateMachine(){
        //Clear, Execute , Exit , Print and Compile methods
        //The system that waits for input
        this.running = true;
        this.acceptableCommands = new String[]{"clear", "execute", "exit", "print", "compile","load","transitions","initial-state","final-states","states","symbols"};
    }

    public void commandChecker(String[] commandArr){
        String command = commandArr[0].split(" ")[0];
        commandArr = commandArr[0].split(" ");
        int switchIndex = acceptableCommands.length;
        for (int i = 0; i < acceptableCommands.length; i++){
            if (command.equals(acceptableCommands[i])){
                switchIndex = i;
            }
        }
        switch(switchIndex){
            case 0:
                clear();
                break;
            case 1:
                execute();
                break;
            case  2:
                exit();
                break;
            case 3:
                print();
                break;
            case 4:
                compile();
                break;
            case 5:
                load();
                break;
            case 6:
                transitions();
                break;
            case 7:
                initialStates();
                break;
            case 8:
                finalStates();
                break;
            case 9:
                states();
                break;
            case 10:
                symbols(commandArr);
                break;
            default:
                System.out.println("Warning: invalid command");
                break;
        }
    }
    private void symbols(String[] commandArr){
        Iterator<Symbols> symbolsIterator = symbols.iterator();
        if (commandArr.length == 1){
            while (symbolsIterator.hasNext()){
                System.out.println(symbolsIterator.next().getSymbolName());
            }
        }else {
            //fill!
        }
    }
    private void states(){};
    private void finalStates(){};
    private void initialStates(){};
    private void transitions(){};
    private void load(){};

    public String getInput(){
        Scanner input = new Scanner(System.in);
        System.out.print("? ");
        return input.nextLine();
    }
    
    public void exit(){
        System.out.println("TERMINATED BY USER");
        running = false;
    }

    public boolean isRunning(){
        return running;
    }

    public String[] inputModifier(String input){
        return input.trim().toLowerCase().split(";");
    }
    public void execute(){
    }
    public void print(){
    }
    public void compile(){
    }
    public void clear(){
        transitions = new HashSet<>();
        symbols = new HashSet<>();
        states = new HashSet<>();
    }
}
