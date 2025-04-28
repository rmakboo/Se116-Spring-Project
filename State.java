public class State {
    //Restores States
    //Declares initial-final state
    private String stateName;
    private boolean isFinalState;


    public State(String stateName){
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
