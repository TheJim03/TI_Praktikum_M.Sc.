import java.util.LinkedHashMap;
import java.util.Map;

public class SymbolTable {

    private final Map<String, Integer> registerOfVariable = new LinkedHashMap<>();

    public void declare(Token variable) throws DuplicateDeclarationException {
        if (isDeclared(variable)) {
            throw new DuplicateDeclarationException(variable);
        }
        int nextRegister = registerOfVariable.size() + 1;
        registerOfVariable.put(variable.image, nextRegister);
    }

    public int registerOf(Token variable) throws UndeclaredVariableException {
        if (!isDeclared(variable)) {
            throw new UndeclaredVariableException(variable);
        }
        return registerOfVariable.get(variable.image);
    }

    public int firstFreeRegister() {
        return registerOfVariable.size() + 1;
    }

    private boolean isDeclared(Token variable) {
        return registerOfVariable.containsKey(variable.image);
    }

    @Override
    public String toString() {
        return registerOfVariable.toString();
    }
}