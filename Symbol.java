public class Symbol {
    //Restores symbols
    private String symbolName;
    private boolean isValid;


    public Symbol(String symbolName){
        this.symbolName = symbolName;
        this.isValid = false;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public String getSymbolName() {
        return symbolName;
    }
    public void setSymbolName(String symbolName) {
        this.symbolName = symbolName;
    }
}
