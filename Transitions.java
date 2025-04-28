
public class Transitions {
    private Symbol symbol;
    private State currentState;
    private State finalState;




    public Symbol getSymbol() {
        return symbol;
    }
    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }
    public State getCurrentState() {
        return currentState;
    }
    public void setCurrentState(State currentState) {
        this.currentState = currentState;
    }
    public State getFinalState() {
        return finalState;
    }
    public void setFinalState(State finalState) {
        this.finalState = finalState;
    }
}