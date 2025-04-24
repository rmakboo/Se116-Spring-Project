

import java.io.FilenameFilter;
import java.io.IOException;

import java.util.*;

public class BaseFiniteStateMachine {

    private String[] acceptableCommands;
    private boolean running;
    private Set<Symbols> symbols = new HashSet<>();
    private Map<States, Map<Symbols, States>> transitions = new HashMap<>();//daha efektif bir kullanım?
    private Set<States> states = new HashSet<>();
    private States initialState;
    private FileOperations logger = new FileOperations();

    public BaseFiniteStateMachine() {
        //Clear, Execute , Exit , Print and Compile methods
        //The system that waits for input
        this.running = true;
        this.acceptableCommands = new String[]{"clear", "execute", "exit", "print", "compile", "load", "transitions", "initial-state", "final-states", "states", "symbols", "log"};
    }

    public void commandChecker(String[] commandArr, String orginalCommand) throws IOException {
        String command = commandArr[0].split(" ")[0];
        commandArr = commandArr[0].split(" ");
        int switchIndex = acceptableCommands.length;
        for (int i = 0; i < acceptableCommands.length; i++) {
            if (command.equals(acceptableCommands[i])) {
                switchIndex = i;
            }
        }
        if (logger.isLogActive()) {
            logger.writeToLog("User: " + orginalCommand);

        }


        switch(switchIndex)

    {
        case 0:
            clear();
            break;
        case 1:
            execute();
            break;
        case 2:
            exit();
            break;
        case 3:
            print();
            break;
        case 4:
            compile();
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
        if (commandArr.length==1)
        {
           logger.logStop();
        }
        else if (commandArr.length>=2)
        {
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
    private void states(String[] commandArr){//eksik var mı kontrol edilmedi
        String[] line= commandArr[0].split(" ");//command de dahil şu anda
        if(line.length==1){
            boolean isFirst=true;
            for(States state:states){
                if(!isFirst) System.out.println(",");
                System.out.println(state.getStateName());
                isFirst=false;
            }
        }
        int length=line.length;//bu states arrayinin 0.indexi command o yuzden index olarak i=1den baslıcam statelerin sayısı için
        List<String> invalidStates=new ArrayList<>();
        boolean isValid=true;
        for(int i=1;i<length;i++){ //alphanumeric kontrolü for içinde yapılıyor
            for(char c:line[i].toCharArray()){
                if(!Character.isLetterOrDigit(c)) {
                    invalidStates.add(line[i]);
                    isValid = false;
                }else{
                    States temp=new States(line[i]);
                    if (!states.add(temp)) System.out.println("Warning: "+temp.getStateName()+ " was already declared as a state");
                }
            }
        }
        if(!isValid){
            System.out.print("Warning: invalid states ");
            for (int i = 0; i < invalidStates.size(); i++) {
                System.out.print(invalidStates.get(i));
                if (i < invalidStates.size() - 1)   System.out.print(", "); // Son eleman değilse virgül koyuyo
            }
        }

    };


    private void finalState(String[] commandArr) {
        if (commandArr.length == 1) {
            System.out.println("Warning: there were no final states that were declared");
        } else {
            List<String> invalidFinalStates = new ArrayList<>();
            for (int i = 1; i < commandArr.length; i++) {
                States finalStates = new States(commandArr[i]);
                if (!isAlphaNumeric(finalStates.getStateName())) {
                    invalidFinalStates.add(finalStates.getStateName());
                } else {
                    //Checks whether the given state is already declined

                    boolean isAlreadyDeclined = false;
                    for (States state : states) {
                        if (finalStates.getStateName().equals(state.getStateName())) {
                            System.out.println("Warning : " + finalStates.getStateName() + " was already declared as a state");
                            isAlreadyDeclined = true;
                            break;
                        }
                    }
                    if (!isAlreadyDeclined) {
                        finalStates.setFinalState(true);
                        states.add(finalStates);
                        System.out.print(finalStates.getStateName()+" declared as a state");
                    }

                }
            }
            boolean isFirst = true;
            for (String invalidStates : invalidFinalStates) {
                if (!isFirst) System.out.print(",");
                isFirst = false;
                System.out.print(invalidStates);
            }
            System.out.println();

        }
    }

    private void initialState(String[] commandArr) {
        if (commandArr.length != 2) System.out.println("Warning : Only one state can be declared as initial-state!");
        else if (!isAlphaNumeric(commandArr[commandArr.length - 1]))
            System.out.println("Warning : invalid state " + commandArr[commandArr.length - 1]);
        else {
            initialState = new States(commandArr[commandArr.length - 1]);
            boolean isAlreadyDeclared = false;
            for (States state : states) {
                if (initialState.getStateName().equals(state.getStateName())) {
                    isAlreadyDeclared = true;
                    break;
                }
            }
            if (!isAlreadyDeclared) {
                states.add(initialState);
                System.out.println("Warning: " + initialState + " was not previously declared as a state");
            }
        }
    }//✅

    private void transitions(String[] commandArr){  //eksik var mı kontrol edilmedi

        String[] detail = commandArr[1].split(",");

        for(String data: detail) {
            if (data.trim().isEmpty()) continue;
            String[] details = data.trim().split(" ");
            if (details.length != 3) {
                System.out.println("Invalid transition format: " + data.trim());
                continue;
            }
            String symbol = details[0];
            if (symbol.length()!=1|| !isAlphaNumeric(symbol)) {
                System.out.println("invalid symbol " + symbol + " (must be 1 alphanumeric character)");
                continue;
            }
            String currentState = details[1];
            if (!isAlphaNumeric(currentState)) {
                System.out.println("invalid state " + currentState + " (must be alphanumeric)");
                continue;
            }

            String finalState = details[2];
            if (!isAlphaNumeric(finalState)) {
                System.out.println("invalid state " + finalState + " (must be alphanumeric)");
                continue;
            }

            Symbols symbolObj = null;
            States initialStateObj = null;
            States finalStateObj = null;


            for (Symbols currentSymbol : symbols) {
                if (currentSymbol.getSymbolName().equals(symbol)) {
                    symbolObj = currentSymbol;

                    break;
                }
            }
            if (symbolObj == null) {
                System.out.println("invalid symbol " + symbol);
                continue;
            }


            for (States state : states) {
                if (state.getStateName().equals(currentState)) {
                    initialStateObj = state;

                }
                if (state.getStateName().equals(finalState)) {
                    finalStateObj = state;

                }
            }
            if (initialStateObj == null){
                System.out.println("invalid state " + currentState);
                continue;
            }

            if (finalStateObj == null) {
                System.out.println("invalid state " + finalState);
                continue;
            }
            //yukarıda sembol ve statelerin varligi kontrol edildi



            Map<Symbols, States> innerMap = transitions.get(initialStateObj);
            if (innerMap == null) {
                innerMap = new HashMap<>();
                transitions.put(initialStateObj, innerMap);
            }

            if (innerMap.containsKey(symbolObj)) {
                System.out.println("Warning: transition already exists for <" + symbol + ", " + currentState + ">.");
            }
            innerMap.put(symbolObj, finalStateObj);

        }


    };
    private void load(String[] commandArr) {
        if (commandArr.length < 2) {
            System.out.println("Warning: LOAD command requires a filename");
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
                // Mevcut FSM'i güncellemek için alanları kopyalayalım
                this.symbols = loadedFSM.symbols;
                this.states = loadedFSM.states;
                this.transitions = loadedFSM.transitions;
                this.initialState = loadedFSM.initialState;
                System.out.println("FSM loaded from binary file ");
            }
        } else {
            System.out.println("LOAD Warning: Invalid file extension. Only .txt or .fs allowed ");
        }
    }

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
     public void print( ) {
        ArrayList<Symbols> symbolsArrayList =  new ArrayList<>();
        for(Symbols symbolsFor : symbols)
        {
            symbolsArrayList.add(symbolsFor);
          }
        int sizeSymbol=symbolsArrayList.size();
        System.out.print("SYMBOLS{");
        for (int i=0; i<sizeSymbol; i++)
        {
            System.out.print(symbolsArrayList.get(i).getSymbolName());
            if (i<sizeSymbol -1)
            {
                System.out.print(",");
            }
        }
        System.out.print("}");

        ArrayList<States> statesArrayList=new ArrayList<>();
        for(States statesFor : states)
        {
            statesArrayList.add(statesFor);

        }
        int statesSize= statesArrayList.size();

        System.out.print("STATES{");
        for(int i=0; i<statesSize; i++)
        {
            System.out.print(statesArrayList.get(i).getStateName());
            if (i<statesSize-1)
            {
                System.out.print(",");
            }

        }
        System.out.print("}");
        System.out.println("INITIAL STATE " + initialState.getStateName());
        System.out.print("FINAL STATES{");
        boolean FlagFINAL =true;
        for (int i = 0; i < statesSize; i++) {

            if (statesArrayList.get(i).isFinalState()) {
                if (FlagFINAL)
                {
                    System.out.print(statesArrayList.get(i).getStateName());
                    FlagFINAL =false;
                }

                else {System.out.print(","+statesArrayList.get(i).getStateName());
                    FlagFINAL =false;}
            }

        }
        System.out.print("}");

         System.out.print("TRANSITIONS {");
         boolean first = true;
         for (States current : transitions.keySet()) { //ArrayList Map ile degistirildi
             Map<Symbols, States> innerMap = transitions.get(current);
             for (Symbols symbol : innerMap.keySet()) {
                 States next = innerMap.get(symbol);

                 if (!first) System.out.print(", ");
                 System.out.print(symbol.getSymbolName() + " " + current.getStateName() + " " + next.getStateName());
                 first = false;
             }
         }
         System.out.println("}");

     }

    public void compile(){
    }
    public void clear(){
        transitions = new HashMap<>();
        symbols = new HashSet<>();
        states = new HashSet<>();
    }
}
