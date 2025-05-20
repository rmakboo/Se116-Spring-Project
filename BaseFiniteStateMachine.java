
import java.io.*;
import java.util.*;

public class BaseFiniteStateMachine implements Serializable {

    private static final long serialVersionUID = 1L;

    private String[] acceptableCommands;
    private boolean running;
    private Set<Symbol> symbols = new LinkedHashSet<>();
    private Map<State, Map<Symbol, State>> transitions = new HashMap<>();//daha efektif bir kullanım?
    private Set<State> states = new LinkedHashSet<>();
    private State initialState;
    private List<State> finalState=new ArrayList<>();
    private transient FileOperations logger = new FileOperations();

    public BaseFiniteStateMachine() {
        //Clear, Execute , Exit , Print and Compile methods
        //The system that waits for input
        this.running = true;
        this.acceptableCommands = new String[]{"clear", "execute", "exit", "print", "compile", "load", "transitions", "initial-state", "final-states", "states", "symbols", "log"};
    }

    public void commandChecker(String[] commandArr, String originalCommand, int lineNum) throws IOException {



        // commandArr = ['Symbols','1' ,'2','3']
        String command = commandArr[0].split(" ")[0].toLowerCase(Locale.ROOT);
        //Specialized for transitions method
        if (command.equals("transitions")) {
            commandArr = new String[]{"transitions", commandArr[0].substring("transitions".length()).trim()};
        } else {

            commandArr = commandArr[0].split("\\s+");

        }


        int switchIndex = acceptableCommands.length;
        for (int i = 0; i < acceptableCommands.length; i++) {
            if (command.equals(acceptableCommands[i])) {
                switchIndex = i;
            }
        }



        switch (switchIndex) {
            case 0:
                clear();
                break;
            case 1:
                execute(commandArr, lineNum);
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
                load(commandArr,originalCommand);
                break;
            case 6:
                transitions(commandArr, lineNum);
                break;
            case 7:
                initialState(commandArr,lineNum);
                break;
            case 8:
                finalState(commandArr, lineNum);
                break;
            case 9:
                states(commandArr, lineNum);
                break;
            case 10:
                symbols(commandArr,lineNum);
                break;
            case 11:
                logOperation(commandArr);
                break;
            default:
                String warning="";
                if(lineNum>0) {
                    warning = "Line " + lineNum + " Warning: invalid command";
                }else{
                    warning = "Warning: invalid command";
                }
                System.out.println(warning);

                if (logger.isLogActive()) {
                    logger.writeToLog(  warning);
                }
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


    private void symbols(String[] commandArr,int lineNum){//✅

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
                        if(lineNum>0) {
                            System.out.println("Line " + lineNum + " Warning:" + symbolName + " was already declared as a symbol");
                        }else{
                            System.out.println("Warning:" + symbolName + " was already declared as a symbol");
                        }
                        if(logger.isLogActive()){
                            logger.writeToLog("Line "+lineNum+ " Warning:" + symbolName + " was already declared as a symbol");
                        }
                        isValid = false;
                        break;
                    }
                }
                for (State s : states) {
                    if (s.getStateName().equals(symbolName)) {
                        if(lineNum>0) {
                            System.out.println("Line " + lineNum + " Warning: " + symbolName + " is both a symbol and a state");
                        }else{
                            System.out.println("Warning: " + symbolName + " is both a symbol and a state");
                        }
                        if(logger.isLogActive()){
                            logger.writeToLog("Line "+lineNum+ " Warning: " + symbolName + " is both a symbol and a state");
                        }
                    }
                }
                if (isValid) { //new symbol

                    if (isAlphaNumeric(symbolName)&& symbolName.length()==1) {
                        Symbol temp = new Symbol(symbolName);
                        symbols.add(temp);
                    } else {
                        invalidSymbols.add(symbolName);
                    }
                }
            }
            if (!invalidSymbols.isEmpty()) {
                StringBuilder warn= new StringBuilder();
                if(lineNum>0) {
                    warn = new StringBuilder("Line " + lineNum + " Warning: invalid symbols ");
                }else{
                    warn = new StringBuilder("Warning: invalid symbols ");
                }

                for (int i = 0; i < invalidSymbols.size(); i++) {
                    warn.append(invalidSymbols.get(i));
                    if (i < invalidSymbols.size() - 1) {
                        warn.append(", ");
                    }
                }

                String warnStr = warn.toString();
                System.out.println(warnStr);
                if (logger.isLogActive()) {
                    logger.writeToLog(warnStr);
                }

            }


        }
    }//✅

    private void states(String[] commandArr, int lineNum){ //✅
        if (commandArr.length == 1) {
            boolean isFirst = true;
            for (State state : states) {
                if (!isFirst) System.out.print(",");
                System.out.print(state.getStateName());
                isFirst = false;
            }
            System.out.println();
        } else {
            int length = commandArr.length;
            for (int i = 1; i < length; i++) {
                String stateName=commandArr[i].replace(",", "").toUpperCase(Locale.ROOT);
                boolean isValid = true;
                if (!isAlphaNumeric(stateName)) {
                    if(lineNum>0) {
                        System.out.println("Line " + lineNum + " Warning: invalid state " + stateName);
                    }else{
                        System.out.println("Warning: invalid state " + stateName);
                    }
                    if (logger.isLogActive()) {
                        logger.writeToLog("Line "+lineNum+" Warning: invalid state " + stateName);
                    }
                    continue;
                }

                for (String cmd : acceptableCommands) {
                    if (cmd.equalsIgnoreCase(stateName.toLowerCase(Locale.ROOT))) {
                        if(lineNum>0) {
                            System.out.println("Line " + lineNum + " Warning: " + stateName + " cannot be used as a state name (reserved command)");
                        }else{
                            System.out.println("Warning: " + stateName + " cannot be used as a state name (reserved command)");
                        }
                        if (logger.isLogActive()) {
                            logger.writeToLog("Line " + lineNum + " Warning: " + stateName + " cannot be used as a state name (reserved command)");
                        }
                        isValid = false;
                        break;
                    }
                }

                for (State state : states) {
                    if (state.getStateName().equals(stateName)) {
                        if(lineNum>0) {
                            System.out.println("Line " + lineNum + " Warning: " + stateName + " was already declared as a state");
                        }else{
                            System.out.println("Warning: " + stateName + " was already declared as a state");

                        }
                        if (logger.isLogActive()) {
                            logger.writeToLog("Line "+lineNum+" Warning: " + stateName + " was already declared as a state");
                        }
                        isValid = false;
                    }
                }

                for (Symbol sym : symbols) {
                    if (sym.getSymbolName().equals(stateName)) {
                        if(lineNum>0) {
                            System.out.println("Line " + lineNum + " Warning: " + stateName + " is both a symbol and a state");
                        }else{
                            System.out.println("Warning: " + stateName + " is both a symbol and a state");

                        }
                        if(logger.isLogActive()){
                            logger.writeToLog("Line "+lineNum+ " Warning: " + stateName + " is both a symbol and a state");
                        }
                    }
                }

                if (isValid) {
                    states.add(new State(stateName));
                }
            }
        }
    }


    private void finalState(String[] commandArr, int lineNum) {
        if (commandArr.length == 1) {
            if(lineNum>0) {
                System.out.println("Line " + lineNum + " Warning: there were no final states that were declared");
            }else{
                System.out.println("Warning: there were no final states that were declared");
            }
            if(logger.isLogActive()){
                logger.writeToLog("Line "+lineNum+ " Warning: there were no final states that were declared");
            }
        } else {
            for (int i = 1; i < commandArr.length; i++) {
                String stateName = commandArr[i].replace(",","").toUpperCase(Locale.ROOT);
                if (!isAlphaNumeric(stateName)) {
                    if(lineNum>0) {
                        System.out.println("Line " + lineNum + " Warning: invalid state " + stateName);
                    }else{
                        System.out.println("Warning: invalid state " + stateName);

                    }
                    if(logger.isLogActive()){
                        logger.writeToLog("Line "+lineNum+" Warning: invalid state " + stateName);
                    }
                    continue;
                }

                State newFinal = new State(stateName);
                boolean isAlreadyDeclared = false;


                for (State s : states) {
                    if (s.getStateName().equals(stateName)) {
                        newFinal = s;
                        isAlreadyDeclared=true;
                        break;
                    }
                }

                if (!isAlreadyDeclared) {
                    if(lineNum>0) {
                        System.out.println("Line " + lineNum + " Warning: " + stateName + " was not previously declared as a state");
                    }else{
                        System.out.println("Warning: " + stateName + " was not previously declared as a state");

                    }
                    if (logger.isLogActive()) {
                        logger.writeToLog("Line "+lineNum+" Warning: " + stateName + " was not previously declared as a state");
                    }
                }




                states.add(newFinal);
                newFinal.setFinalState(true);
                finalState.add(newFinal);
            }
        }
    }

    private void initialState(String[] commandArr, int lineNum) {
        if (commandArr.length != 2) {
            if(lineNum>0) {
                System.out.println("Line " + lineNum + " Warning : Only one state can be declared as initial-state!");
            }else{
                System.out.println("Warning : Only one state can be declared as initial-state!");

            }
            if (logger.isLogActive()) {
                logger.writeToLog("Line "+lineNum+" Warning : Only one state can be declared as initial-state!");
            }

        }
        else if (!isAlphaNumeric(commandArr[1])){
            if(lineNum>0) {
                System.out.println("Line " + lineNum + " Warning : invalid state " + commandArr[1]);
            }else{
                System.out.println("Warning : invalid state " + commandArr[1]);

            }
            if (logger.isLogActive()) {
                logger.writeToLog("Line " + lineNum + " Warning : invalid state " + commandArr[1]);
            }
        }
        else {
            String stateName = commandArr[1].replace(",", "").toUpperCase(Locale.ROOT);
            State newInitial = new State(stateName);

            boolean isAlreadyDeclared = false;
            for (State state : states) {
                if (state.getStateName().equals(stateName)) {
                    isAlreadyDeclared = true;
                    newInitial = state; // var olan state'i kullan
                    break;
                }
            }

            if (!isAlreadyDeclared) {
                if(lineNum>0) {
                    System.out.println("Line " + lineNum + " Warning: " + stateName + " was not previously declared as a state");
                }else{
                    System.out.println("Warning: " + stateName + " was not previously declared as a state");

                }
                if (logger.isLogActive()) {
                    logger.writeToLog("Line "+lineNum+" Warning: " + stateName + " was not previously declared as a state");
                }
                states.add(newInitial);
            }


            initialState = newInitial;
        }
    }

    private void transitions(String[] commandArr, int lineNum) {
        if (commandArr.length < 2) {
            if(lineNum>0){
                System.out.println("Line "+lineNum+" Warning: TRANSITIONS command requires transition data");
            }else{
                System.out.println("Warning: TRANSITIONS command requires transition data");
            }
            return;
        }
        List<String> errors = new ArrayList<>();
        String[] transitionEntries = commandArr[1].trim().split("\\s*,\\s*");


        for (String entry : transitionEntries) {
            entry = entry.trim();
            if (entry.isEmpty()) continue;

            String[] parts = entry.split("\\s+");
            if (entry.contains(",,") || entry.endsWith(",")) {
                if(lineNum>0) {
                    errors.add("Line " + lineNum + " unexpected comma character");
                }else{
                    errors.add("unexpected comma character");
                }
            }
            // Eğer sembol aynı zamanda state adıysa uyarı ver

            if (parts.length >= 1) {
                String symbolStr = parts[0].replace(",", "");
                for (State s : states) {
                    if (s.getStateName().equalsIgnoreCase(symbolStr)) {
                        if (lineNum > 0) {
                            errors.add("Line " + lineNum + " Warning: " + symbolStr + " is both a symbol and a state");
                        }else{
                            errors.add(symbolStr + " is both a symbol and a state");

                        }

                        break;
                    }
                }
            }


            if (parts.length != 3) {
                if (parts.length >=3  && isAlphaNumeric(parts[1])) {
                    boolean isPart1Exist=false;
                    boolean isPart2Exist=false;

                    for(State state : states) {
                        if (state.getStateName().equals(parts[1].toUpperCase(Locale.ROOT))) {
                            isPart1Exist = true;
                            break;
                        }
                    }
                    for(State state: states){
                        if(state.getStateName().equals(parts[2].toUpperCase(Locale.ROOT))){
                            isPart2Exist=true;
                            break;
                        }
                    }
                    if(!isPart1Exist){
                        if(lineNum>0) {
                            errors.add("Line " + lineNum + " Invalid state " + parts[1].toUpperCase(Locale.ROOT));
                        }else {
                            errors.add("Invalid state " + parts[1].toUpperCase(Locale.ROOT));

                        }
                    }
                    if(!isPart2Exist){
                        if(lineNum>0) {
                            errors.add("Line " + lineNum + " Invalid state " + parts[2].toUpperCase(Locale.ROOT));
                        }else{
                            errors.add("Invalid state " + parts[2].toUpperCase(Locale.ROOT));

                        }
                    }
                }
                if(lineNum>0) {
                    errors.add("Line " + lineNum + " comma or semicolon expected");
                }else{
                    errors.add("comma or semicolon expected");

                }
                continue;

            }
            String symbolStr = parts[0];
            String currentStateStr = parts[1].replace(",", "").toUpperCase(Locale.ROOT);
            String nextStateStr = parts[2].replace(",", "").toUpperCase(Locale.ROOT);

            boolean validSymbol = true;
            boolean validCurrentState = true;
            boolean validNextState = true;

            if (!isAlphaNumeric(symbolStr) || symbolStr.length() != 1) {
                if(lineNum>0) {
                    errors.add("Line " + lineNum + " invalid symbol " + symbolStr);
                }else{
                    errors.add("invalid symbol " + symbolStr);

                }
                validSymbol = false;
            }

            Symbol symbolObj = null;
            for (Symbol s : symbols) {
                if (s.getSymbolName().equalsIgnoreCase(symbolStr)) {
                    symbolObj = s;
                    break;
                }
            }
            if (symbolObj == null) {
                if(lineNum>0) {
                    errors.add("Line " + lineNum + " invalid symbol " + symbolStr);
                }else{
                    errors.add("invalid symbol " + symbolStr);

                }
                validSymbol = false;
            }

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
                if(lineNum>0) {
                    errors.add("Line " + lineNum + " invalid state " + currentStateStr);
                }else{
                    errors.add("invalid state " + currentStateStr);

                }
                validCurrentState = false;
            }
            if (nextStateObj == null) {
                if(lineNum>0) {
                    errors.add("Line " + lineNum + " invalid state " + nextStateStr);
                }else{
                    errors.add("invalid state " + nextStateStr);

                }
                validNextState = false;
            }

            if (validSymbol && validCurrentState && symbolObj != null && currentStateObj != null) {
                Map<Symbol, State> innerMap = transitions.get(currentStateObj);
                if (innerMap == null) {
                    innerMap = new HashMap<>();
                    transitions.put(currentStateObj, innerMap);
                }

                if (innerMap.containsKey(symbolObj)) {
                    State existingTarget = innerMap.get(symbolObj);
                    if (validNextState && !existingTarget.equals(nextStateObj)) {
                        if(lineNum>0) {
                            errors.add("Line " + lineNum + " transition already exists for <" + symbolStr + "," + currentStateStr + ">");
                        }else{
                            errors.add("transition already exists for <" + symbolStr + "," + currentStateStr + ">");

                        }
                    } else if (!validNextState) {
                        if(lineNum>0) {
                            errors.add("Line " + lineNum + " transition already exists for <" + symbolStr + "," + currentStateStr + ">");
                        }else{
                            errors.add("transition already exists for <" + symbolStr + "," + currentStateStr + ">");

                        }
                    }
                }
                // Sadece geçerli state varsa ekliyor
                if (validNextState) {
                    innerMap.put(symbolObj, nextStateObj);
                }
            }

        }
        if (!errors.isEmpty()) {
            for (String err : errors) {
                System.out.println(err);
            }
            if (logger.isLogActive()) {
                StringBuilder errorMsg = new StringBuilder();
                for (int i = 0; i < errors.size(); i++) {
                    errorMsg.append(errors.get(i));
                    if(i!=errors.size()-1) errorMsg.append("\n");
                }

                logger.writeToLog(errorMsg.toString());
            }
            errors.clear();
        }

    }
    private void load(String[] commandArr, String originalCommand) {

        if (commandArr.length < 2) {
            System.out.println("Warning: LOAD command requires a filename");
            return;
        }

        String filename = commandArr[1].trim();

        if (filename.endsWith(".fs")) {
            BaseFiniteStateMachine loadedFSM = logger.readFromBinaryFile(filename);
            if (loadedFSM != null) {
                this.symbols = loadedFSM.symbols;
                this.states = loadedFSM.states;
                this.transitions = loadedFSM.transitions;
                this.initialState = loadedFSM.initialState;
                this.finalState = loadedFSM.finalState;

                try {
                    logger.logStop();
                } catch (IOException e) {
                    System.out.println("Warning: Failed to stop previous logger.");
                }

                this.logger = new FileOperations();
                System.out.println("FSM loaded from binary file");
            }
        } else if (filename.endsWith(".txt")) {
            List<String> lines = logger.readFromTextFile(filename);
            if (lines == null) {
                System.out.println("Error: Could not read text file: " + filename);
                return;
            }

            int lineNum = 0;

            StringBuilder multiLineCommand = new StringBuilder();
            boolean isWaitingForSemicolon = false;


            boolean isInsideTransitions=false;
            for (String rawLine : lines) {
                lineNum++;
                String trimmedLine = rawLine.replaceAll("[\\r\\n]+", "").trim();


                if (trimmedLine.isEmpty() || trimmedLine.startsWith(";")) continue;

                boolean containsSemicolon = rawLine.contains(";");
                String trimmedCmd = trimmedLine.toLowerCase(Locale.ROOT);


                if (trimmedCmd.startsWith("transitions")) {
                    isInsideTransitions = true;
                }

                if (containsSemicolon && isInsideTransitions) {
                    isInsideTransitions = false;
                }

                if (!containsSemicolon && !isInsideTransitions) {
                    String warn = "Line " + lineNum + ": Warning: semicolon expected";
                    System.out.println(warn);
                    if (logger.isLogActive()) {
                        logger.writeToLog(warn);
                    }
                }

                int semicolonIndex = trimmedLine.indexOf(';');
                if (semicolonIndex != -1) {
                    trimmedLine = trimmedLine.substring(0, semicolonIndex).trim();
                }

                if (!trimmedLine.isEmpty()) {
                    multiLineCommand.append(trimmedLine).append(" ");
                }

                if (containsSemicolon) {
                    isWaitingForSemicolon = false;

                    String fullCommand = multiLineCommand.toString().trim().replaceAll("\r", "");
                    multiLineCommand.setLength(0);

                    String[] commandsInLine = fullCommand.split(";");
                    for (String rawCommand : commandsInLine) {
                        String command = rawCommand.trim();
                        if (!command.isEmpty()) {
                            try {
                                commandChecker(new String[]{command}, command,lineNum);
                            } catch (Exception e) {
                                String errMsg = "Line " + lineNum + ": " + e.getMessage();
                                System.out.println(errMsg);
                                if (logger.isLogActive()) logger.writeToLog(errMsg);
                            }
                        }
                    }
                } else {
                    isWaitingForSemicolon = true;
                }
            }

            if (isWaitingForSemicolon) {
                String warn = "Warning: semicolon expected at end of file";
                System.out.println(warn);
                if (logger.isLogActive()) logger.writeToLog(warn);
            }

        } else {
            System.out.println("Warning: LOAD supports only .fs or .txt files");
        }
    }



    public String getInput() {
        Scanner input = new Scanner(System.in);
        StringBuilder builder = new StringBuilder();
        System.out.print("? ");
        String firstLine = input.nextLine().trim();

        boolean isMultiline = firstLine.toLowerCase(Locale.ROOT).startsWith("transitions");

        builder.append(firstLine).append(" ");
        if (!firstLine.contains(";") && isMultiline) {
            String line;
            while (true) {
                System.out.print("  ");
                line = input.nextLine().trim();
                builder.append(line).append(" ");
                if (line.contains(";")) break;
            }
        }

        String fullCommand = builder.toString().trim();
        int semiIndex = fullCommand.indexOf(';');
        if (semiIndex != -1) {
            fullCommand = fullCommand.substring(0, semiIndex + 1);
        }

        return fullCommand;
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

    public void execute(String[] commandArr,int lineNum) {
        if (commandArr.length != 2) {
            if(lineNum>0){
                System.out.println("Line "+ lineNum+ " Warning: EXECUTE command requires exactly one input string");
            }else {
                System.out.println("Warning: EXECUTE command requires exactly one input string");
            }
            if (logger.isLogActive()) {
                logger.writeToLog("Line "+ lineNum+ " Warning: EXECUTE command requires exactly one input string");
            }
            return;
        }

        if (initialState == null) {
            if(lineNum>0){
                System.out.println("Line "+ lineNum+ " Error: No initial state declared");
            }else {
                System.out.println("Error: No initial state declared");
            }
            if (logger.isLogActive()) {
                logger.writeToLog("Line "+ lineNum+" Error: No initial state declared");
            }
            return;
        }

        boolean hasFinalState = false;
        for (State s : states) {
            if (s.isFinalState()) {
                hasFinalState = true;
                break;
            }
        }
        if (!hasFinalState) {
            if(lineNum>0){
                System.out.println("Line "+ lineNum+" Warning: no final states declared");
            }else {
                System.out.println("Warning: no final states declared");
            }
            if (logger.isLogActive()) {
                logger.writeToLog("Line "+ lineNum+" Error: No final states declared");
            }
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
                if(lineNum>0){
                    System.out.println("Line "+ lineNum+" Error: Symbol '" + ch + "' is not defined.");
                }else {
                    System.out.println("Error: Symbol '" + ch + "' is not defined.");
                }
                if (logger.isLogActive()) {
                    logger.writeToLog("Line "+ lineNum+" Error: Symbol '" + ch + "' is not defined.");
                }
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
        StringBuilder logLine = new StringBuilder();
        for (String stateName : stateSequence) {
            System.out.print(stateName + " ");
            logLine.append(stateName).append(" ");
        }

        if (currentState.isFinalState()) {
            System.out.println("YES");
            logLine.append("YES");
        } else {
            System.out.println("NO");
            logLine.append("NO");
        }

        if (logger.isLogActive()) {
            logger.writeToLog(logLine.toString().trim());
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
        for (State current : transitions.keySet()) {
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

    public void compile(String[]commandArr) {
        if (symbols.isEmpty() || states.isEmpty() || initialState == null || finalState.isEmpty() || transitions.isEmpty()) {
            String error = "ERROR: FSM is incomplete. Cannot compile.";
            System.out.println(error);
            if (logger.isLogActive()) {
                logger.writeToLog(error);
            }
            return;
        }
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
            System.out.println("Reason: " + e.getMessage());
        }
    }


    public void clear() {
        transitions = new HashMap<>();
        symbols = new LinkedHashSet<>();
        states = new LinkedHashSet<>();
        initialState = null;
        finalState = new ArrayList<>();
    }

}