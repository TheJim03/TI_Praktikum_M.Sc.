public class UndeclaredVariableException extends CompilerException {

    public UndeclaredVariableException(Token variable) {
        super("Variable '" + variable.image + "' ist nicht deklariert", variable);
    }
}