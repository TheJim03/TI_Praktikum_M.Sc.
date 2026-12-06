public class DuplicateDeclarationException extends CompilerException {

    public DuplicateDeclarationException(Token variable) {
        super("Variable '" + variable.image + "' ist mehrfach deklariert", variable);
    }
}