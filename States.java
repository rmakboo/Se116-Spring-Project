import java.util.Set;

public class States {
    //Restores States
    //Declares initial-final state
    private String stateName;
    private boolean isFinalState;


    public States(String stateName){
        this.stateName = stateName;
    }


    public boolean isFinalState() {
        return isFinalState;
    }

    public void setFinalState(boolean finalState) {
        isFinalState = finalState;
    }

    public String getStateName() {
        return stateName;
    }
    public void setStateName(String stateName) {
        this.stateName = stateName;
    }
}
