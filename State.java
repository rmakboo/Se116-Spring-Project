import java.io.Serializable;

public class State implements Serializable {
    private static final long serialVersionUID = 1L;
    //Restores States
    //Declares initial-final state
    private String stateName;
    private boolean isFinalState;


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        State state = (State) obj;
        return stateName.equalsIgnoreCase(state.stateName);
    }

    @Override
    public int hashCode() {
        return stateName.toLowerCase().hashCode();
    }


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
