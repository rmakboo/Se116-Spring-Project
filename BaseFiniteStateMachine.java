import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.*;

public class BaseFiniteStateMachine {

    private String[] acceptableCommands;
    private boolean running;
    private Set<Symbol> symbols = new LinkedHashSet<>();
    private Map<State, Map<Symbol, State>> transitions = new HashMap<>();//daha efektif bir kullanım?
    private Set<State> states = new LinkedHashSet<>();
    private State initialState;
    private State finalState;
    private FileOperations logger = new FileOperations();

    public BaseFiniteStateMachine() {
        //Clear, Execute , Exit , Print and Compile methods
        //The system that waits for input
        this.running = true;
        this.acceptableCommands = new String[]{"clear", "execute", "exit", "print", "compile", "load", "transitions", "initial-state", "final-states", "states", "symbols", "log"};
    }
    //? SYMBOLS 1 2 3;
    //command = SYMBOLS
    //commandArr = ['SYMBOLS','1', '2','3']

    public void commandChecker(String[] commandArr, String originalCommand) throws IOException {
        // commandArr = ['Symbols','1' ,'2','3']
        String command = commandArr[0].split(" ")[0].toLowerCase();
        //Specialized for transitions method
        if (command.equals("transitions")) {
            commandArr = commandArr[0].split(command + " ");
        } else {
            commandArr = commandArr[0].split(" ");
        }


        int switchIndex = acceptableCommands.length;
        for (int i = 0; i < acceptableCommands.length; i++) {
            if (command.equals(acceptableCommands[i])) {
                switchIndex = i;
            }
        }
        if (logger.isLogActive()) {
            logger.writeToLog("User: " + originalCommand);

        }


        switch (switchIndex) {
            case 0:
                clear();
                break;
            case 1:
                execute(commandArr);
                break;
            case 2:
                exit();
                break;
            case 3:
                print();
                break;
            case 4:
                compile(commandArr);
                break;
            case 5:
                load(commandArr);
                break;
            case 6:
                transitions(commandArr);
                break;
            case 7:
                initialState(commandArr);
                break;
            case 8:
                finalState(commandArr);
                break;
            case 9:
                states(commandArr);
                break;
            case 10:
                symbols(commandArr);
                break;
            case 11:
                logOperation(commandArr);
                break;
            default:
                System.out.println("Warning: invalid command");
                break;


        }
    }

    private void logOperation(String[] commandArr) throws IOException {
        if (commandArr.length == 1) {
            logger.logStop();
        } else if (commandArr.length >= 2) {
            logger.logStop();
            logger.log(commandArr[1]);
        }
    }

    public boolean isAlphaNumeric(String text) {
        char[] characters = text.toCharArray();
        for (char character : characters) {
            if (!Character.isLetterOrDigit(character)) {
                return false;
            }
        }
        return true;
    }


    private void symbols(String[] commandArr) {//✅

        Iterator<Symbol> symbolsIterator = symbols.iterator();
        if (commandArr.length == 1) {
            // commandArr-->{'SYMBOLS'}
            //means that 'print symbols'

            boolean isFirst = true;

            while (symbolsIterator.hasNext()) {
                if (!isFirst) {
                    System.out.print(", ");
                }
                System.out.print(symbolsIterator.next().getSymbolName());
                isFirst = false;
            }
            System.out.println();

        } else {
            //commandArr --> { 'SYMBOLS', '1' , '2' , '3' }
            List<String> invalidSymbols = new ArrayList<>();
            for (int i = 1; i < commandArr.length; i++) {

                boolean isValid = true;
                String symbolName = commandArr[i];

                for (Symbol symbol : symbols) { //Check redeclaration
                    if (symbol.getSymbolName().equals(symbolName)) {
                        System.out.println("Warning:" + symbolName + " was already declared as a symbol");
                        isValid = false;
                        break;
                    }
                }
                if (isValid) { //new symbol

                    if (isAlphaNumeric(symbolName)) {
                        Symbol temp = new Symbol(symbolName);
                        symbols.add(temp);
                    } else {
                        invalidSymbols.add(symbolName);
                    }
                }
            }
            if (!invalidSymbols.isEmpty()) {
                System.out.print("Warning: invalid symbols ");
                for (int i = 0; i < invalidSymbols.size(); i++) {
                    System.out.print(invalidSymbols.get(i));
                    if (i < invalidSymbols.size() - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }

        }
    }//✅

    private void states(String[] commandArr) { //✅

        if (commandArr.length == 1) {

            // commandArr--> {'STATES'}

            boolean isFirst = true;

            for (State state : states) {
                if (!isFirst) System.out.print(",");
                System.out.print(state.getStateName());
                isFirst = false;
            }
            System.out.println();
        } else {

            //{ 'STATES','Q1','Q2','Q3'}
            int length = commandArr.length;

            for (int i = 1; i < length; i++) { //alphanumeric check
                boolean isValid = true;
                if (!isAlphaNumeric(commandArr[i])) {
                    System.out.println("Warning: invalid state " + commandArr[i]);
                } else {
                    for (State state : states) {
                        if (state.getStateName().equals(commandArr[i])) {
                            System.out.println("Warning: " + commandArr[i] + " was already declared as a state");

                            isValid = false;
                        }
                    }
                    if (isValid) { //new State
                        states.add(new State(commandArr[i]));
                    }
                }
            }
        }
    }//✅

    private void finalState(String[] commandArr) {
        if (commandArr.length == 1) {
            System.out.println("Warning: there were no final states that were declared");
        } else {
            List<String> invalidFinalState = new ArrayList<>();
            for (int i = 1; i < commandArr.length; i++) {
                String stateName = commandArr[i];
                if (!isAlphaNumeric(stateName)) {
                    invalidFinalState.add(stateName);
                } else {
                    boolean isAlreadyDeclared = false;
                    for (State state : states) {
                        if (state.getStateName().equals(stateName)) {
                            if (!state.isFinalState()) {
                                state.setFinalState(true); // mevcutsa final yap
                                System.out.println("Warning: " + stateName + " was already declared as a state, now marked as final state");
                            } else {
                                System.out.println("Warning: " + stateName + " was already declared as final state");
                            }
                            isAlreadyDeclared = true;
                            break;
                        }
                    }
                    if (!isAlreadyDeclared) {
                        State newFinalState = new State(stateName);
                        newFinalState.setFinalState(true);
                        states.add(newFinalState);
                        System.out.println(newFinalState.getStateName() + " declared as a final state");
                    }
                }
            }
            if (!invalidFinalState.isEmpty()) {
                System.out.print("Warning: invalid states ");
                boolean isFirst = true;
                for (String invalidState : invalidFinalState) {
                    if (!isFirst) System.out.print(",");
                    System.out.print(invalidState);
                    isFirst = false;
                }
                System.out.println();
            }
        }
    }

    private void initialState(String[] commandArr) {
        if (commandArr.length != 2)
            System.out.println("Warning : Only one state can be declared as initial-state!");
        else if (!isAlphaNumeric(commandArr[commandArr.length - 1]))
            System.out.println("Warning : invalid state " + commandArr[commandArr.length - 1]);
        else {
            initialState = new State(commandArr[commandArr.length - 1]);
            boolean isAlreadyDeclared = false;
            for (State state : states) {
                if (initialState.getStateName().equals(state.getStateName())) {
                    isAlreadyDeclared = true;
                    break;
                }
            }
            if (!isAlreadyDeclared) {
                states.add(initialState);
                System.out.println("Warning: " + initialState.getStateName() + " was not previously declared as a state");
            }
        }
    }
    private void transitions(String[] commandArr) {
        if (commandArr.length < 2){
            System.out.println("Warning: TRANSITIONS command requires transition data");
            return;
        }

        String[] transitionEntries = commandArr[1].trim().split(",");
        List<String> errors = new ArrayList<>();

        for (String entry : transitionEntries) {
            entry = entry.trim();
            if (entry.isEmpty()) continue;

            String[] parts = entry.split("\\s+");
            if (parts.length != 3) {
                errors.add("comma or semicolon expected");
                continue;
            }

            String symbolStr = parts[0];
            String currentStateStr = parts[1];
            String nextStateStr = parts[2];

            if (symbolStr.length() != 1 || !isAlphaNumeric(symbolStr)) {
                System.out.println("Warning: invalid symbol " + symbolStr);
            }
            if (!isAlphaNumeric(currentStateStr) || !isAlphaNumeric(nextStateStr)) {
                System.out.println("Warning: invalid state(s) in transition " + entry);
            }
            // Find or reject symbol
            Symbol symbolObj = null;
            for (Symbol s : symbols) {
                if (s.getSymbolName().equalsIgnoreCase(symbolStr)) {
                    symbolObj = s;
                    break;
                }
            }
            if (!isAlphaNumeric(nextStateStr)) {
                errors.add("invalid state " + nextStateStr);
                continue;
            }

            // Find or reject states
            State currentStateObj = null;
            State nextStateObj = null;

            for (State s : states) {
                if (s.getStateName().equalsIgnoreCase(currentStateStr)) {
                    currentStateObj = s;
                }
                if (s.getStateName().equalsIgnoreCase(nextStateStr)) {
                    nextStateObj = s;
                }
            }

            if (currentStateObj == null) {
                System.out.println("Warning: invalid state " + currentStateStr);
                continue;
            }
            if (nextStateObj == null) {
                System.out.println("Warning: invalid state " + nextStateStr);
                continue;
            }

            // Transition map oluşturuluyor
            Map<Symbol, State> innerMap = transitions.get(currentStateObj);
            if (innerMap == null) {
                innerMap = new HashMap<>();
                transitions.put(currentStateObj, innerMap);
            }

            if (innerMap.containsKey(symbolObj)) {
                errors.add("transition already exists for <" + symbolStr + "," + currentStateStr + ">");
            }

            innerMap.put(symbolObj, nextStateObj);
        }

        if (!errors.isEmpty()) {
            System.out.print("Error: ");
            for (int i = 0; i < errors.size(); i++) {
                System.out.print(errors.get(i));
                if (i < errors.size() - 1) System.out.print(". ");
            }
            System.out.println();
        }
    }
    private void load(String[] commandArr) {
        if (commandArr.length < 2) {
            System.out.println("Warning: LOAD command requires a filename ");
            return;
        }

        String filename = commandArr[1];


        if (filename.endsWith(".txt")) {
            List<String> commands = logger.readFromTextFile(filename);
            if (commands != null) {
                for (String commandLine : commands) {
                    if (!commandLine.trim().isEmpty()) {
                        try {
                            commandChecker(new String[]{commandLine}, commandLine);
                        } catch (IOException e) {
                            System.out.println("Error during command execution: " + commandLine);
                        }
                    }
                }
            }
        } else if (filename.endsWith(".fs")) {
            BaseFiniteStateMachine loadedFSM = logger.readFromBinaryFile(filename);
            if (loadedFSM != null) {
                // Mevcut FSM'i güncellemek için alanları kopyalayalandı
                this.symbols = loadedFSM.symbols;
                this.states = loadedFSM.states;
                this.transitions = loadedFSM.transitions;
                this.initialState = loadedFSM.initialState;
                this.finalState = loadedFSM.finalState;

                try {
                    logger.logStop(); // Eğer aktifse kapat
                } catch (IOException e) {
                    System.out.println("Warning: Error stopping previous logger");
                }
                this.logger = new FileOperations(); // YENİ bir boş logger yarat
                System.out.println("FSM loaded from binary file ");
            }
        } else {
            System.out.println("LOAD Warning: Invalid file extension. Only .txt or .fs allowed ");
        }

    }


    public String getInput() {
        Scanner input = new Scanner(System.in);
        StringBuilder fullCommand = new StringBuilder();
        String line;
        boolean firstLine = true;

        do {
            if (firstLine) {
                System.out.print("? ");
                firstLine = false;
            }
            line = input.nextLine();
            fullCommand.append(line).append(" ");
        } while (!line.contains(";"));

        return fullCommand.toString().trim();
    }

    public void exit() {
        System.out.println("TERMINATED BY USER");
        running = false;
    }

    public boolean isRunning() {
        return running;
    }

    public String[] inputModifier(String input) {
        return input.trim().split(";");
    }
    //['SYMBOLS 1 2 3','Comments']
    //? Execute 123;
    ////commandArr = ['Execute','123']
    //

    public void execute(String[] commandArr) {
        if (commandArr.length != 2) {
            System.out.println("err");
            return;
        }

        if (initialState == null) {
            System.out.println("err: no initial state");
            return;
        }

        State currentState = initialState;
        char[] inputChars = commandArr[1].toCharArray();
        List<String> stateSequence = new ArrayList<>();
        stateSequence.add(currentState.getStateName());

        for (char ch : inputChars) {
            Symbol matchedSymbol = null;
            for (Symbol s : symbols) {
                if (s.getSymbolName().equalsIgnoreCase(Character.toString(ch))) {
                    matchedSymbol = s;
                    break;
                }
            }

            if (matchedSymbol == null) {
                System.out.println("err" + ch);
                return;
            }

            Map<Symbol, State> innerMap = transitions.get(currentState);
            if (innerMap == null || !innerMap.containsKey(matchedSymbol)) {
                System.out.println("no");
                return;
            }

            currentState = innerMap.get(matchedSymbol);
            stateSequence.add(currentState.getStateName());
        }

        for (String stateName : stateSequence) {
            System.out.print(stateName + " ");
        }

        if (currentState.isFinalState()) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }




    public void print() {
        ArrayList<Symbol> symbolsArrayList = new ArrayList<>();
        for (Symbol symbolsFor : symbols) {
            symbolsArrayList.add(symbolsFor);
        }
        int sizeSymbol = symbolsArrayList.size();
        System.out.print("SYMBOLS{");
        for (int i = 0; i < sizeSymbol; i++) {
            System.out.print(symbolsArrayList.get(i).getSymbolName());
            if (i < sizeSymbol - 1) {
                System.out.print(",");
            }
        }
        System.out.print("}");
        System.out.println();

        ArrayList<State> statesArrayList = new ArrayList<>();
        for (State statesFor : states) {
            statesArrayList.add(statesFor);

        }
        int statesSize = statesArrayList.size();

        System.out.print("STATES{");
        for (int i = 0; i < statesSize; i++) {
            System.out.print(statesArrayList.get(i).getStateName());
            if (i < statesSize - 1) {
                System.out.print(",");
            }

        }
        System.out.print("}");
        System.out.println();
        System.out.print("INITIAL STATE");
        if (initialState != null) {
            System.out.print(" " + initialState.getStateName());
        }
        System.out.println();


        System.out.print("FINAL STATES {");
        boolean FlagFINAL = true;
        for (int i = 0; i < statesSize; i++) {

            if (statesArrayList.get(i).isFinalState()) {
                if (!FlagFINAL) {
                    System.out.print(",");
                }
                System.out.print(statesArrayList.get(i).getStateName());
                FlagFINAL = false;
            }

        }
        System.out.print("}");
        System.out.println();

        System.out.print("TRANSITIONS");
        boolean first = true;
        for (State current : transitions.keySet()) { //ArrayList Map ile degistirildi
            Map<Symbol, State> innerMap = transitions.get(current);
            for (Symbol symbol : innerMap.keySet()) {
                if (first) {
                    System.out.print(" ");
                    first = false;
                } else {
                    System.out.print(", ");
                }
                System.out.print(symbol.getSymbolName() + " " + current.getStateName() + " " + innerMap.get(symbol).getStateName());
            }
        }
        System.out.println();
    }

    public void compile(String commandArr[]) {
        if (commandArr.length != 2) {
            System.out.println("Warning: COMPILE command requires a filename");
            return;
        }
        String filename = commandArr[1].trim();

        if (!filename.endsWith(".fs")) {
            System.out.println("Warning: filename must end with .fs ");
            return;
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("FSM successfully saved to " + filename);
            logger.writeToLog("FSM compiled and saved to " + filename);
        } catch (IOException e) {
            System.out.println("ERROR: Failed to save FSM to file ");
        }
    }


    public void clear() {
        transitions = new HashMap<>();
        symbols = new LinkedHashSet<>();
        states = new LinkedHashSet<>();
        initialState = null;
        finalState = null;
    }
}

