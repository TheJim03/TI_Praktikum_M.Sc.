public class CompilerException extends Exception {

    public CompilerException(String message, Token position) {
        super(message + " (Zeile " + position.beginLine + ", Spalte " + position.beginColumn + ")");
    }
}