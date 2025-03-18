
public class Transitions {
    private Symbols symbol;
    private States currentState;
    private States finalState;




    public Symbols getSymbol() {
        return symbol;
    }
    public void setSymbol(Symbols symbol) {
        this.symbol = symbol;
    }
    public States getCurrentState() {
        return currentState;
    }
    public void setCurrentState(States currentState) {
        this.currentState = currentState;
    }
    public States getFinalState() {
        return finalState;
    }
    public void setFinalState(States finalState) {
        this.finalState = finalState;
    }
}
