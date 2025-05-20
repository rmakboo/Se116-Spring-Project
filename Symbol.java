import java.io.Serial;
import java.io.Serializable;
import java.util.Locale;

public class Symbol implements Serializable {

    private static final long serialVersionUID = 1L;
    //Restores symbols
    private String symbolName;
    private boolean isValid;


    public Symbol(String symbolName){
        this.symbolName = symbolName;
        this.isValid = false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Symbol symbol = (Symbol) obj;
        return symbolName.equalsIgnoreCase(symbol.symbolName);
    }

    @Override
    public int hashCode() {
        return symbolName.toLowerCase(Locale.ROOT).hashCode();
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
