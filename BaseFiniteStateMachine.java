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
                states(commandArr);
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
    private void states(String[] commandArr){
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

          List<Transitions> TransitionsList = new ArrayList<>(transitions);
          int transSize= TransitionsList.size();
        System.out.print("TRANSITIONS {");
        for (int i=0; i<transSize; i++)
        {
            System.out.print(TransitionsList.get(i).getSymbol().getSymbolName()+" ");
            System.out.print(TransitionsList.get(i).getCurrentState().getStateName()+" ");
            System.out.print(TransitionsList.get(i).getFinalState().getStateName());
            if (i<transSize-1)
            {
                System.out.print(",");
            }
        }
        System.out.println("}");
    }

    public void compile(){
    }
    public void clear(){
        transitions = new HashSet<>();
        symbols = new HashSet<>();
        states = new HashSet<>();
    }
}
