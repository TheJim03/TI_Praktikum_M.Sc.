public class TargetCodeGenerator {

    private final SymbolTable symbols;
    private int labelCount = 0;

    public TargetCodeGenerator(SymbolTable symbols) {
        this.symbols = symbols;
    }

    public UrmSnippet setZero(Token v) throws UndeclaredVariableException {
        int rv = symbols.registerOf(v);
        return new UrmSnippet().add(R(rv) + " = 0");
    }

    public UrmSnippet sequence(UrmSnippet first, UrmSnippet rest) {
        UrmSnippet code = new UrmSnippet().append(first);
        if (rest != null) {
            code.append(rest);
        }
        return code;
    }

    private static String R(int register) {
        return "R" + register;
    }

    public UrmSnippet increment(Token v, Token w) throws UndeclaredVariableException {
        int rv = symbols.registerOf(v);
        int rw = symbols.registerOf(w);
        UrmSnippet code = new UrmSnippet();
        if (rv != rw) {
            code.append(copy(rv, rw));
        }
        return code.add(R(rv) + "++");
    }

    private UrmSnippet copy(int target, int source) {
        int temp = tempRegister();
        String move = newLabel("move");
        String moveBack = newLabel("moveBack");
        String done = newLabel("done");

        return new UrmSnippet()
                .add(R(target) + " = 0")
                .label(move)
                .add("if " + R(source) + " == 0 goto " + moveBack)
                .add(R(source) + "--")
                .add(R(temp) + "++")
                .add("goto " + move)
                .label(moveBack)
                .add("if " + R(temp) + " == 0 goto " + done)
                .add(R(temp) + "--")
                .add(R(target) + "++")
                .add(R(source) + "++")
                .add("goto " + moveBack)
                .label(done);
    }

    private int tempRegister() {
        return symbols.firstFreeRegister() + 2;
    }

    private String newLabel(String name) {
        labelCount++;
        return "#" + name + labelCount;
    }

    public UrmSnippet whileNotEqual(Token v, Token w, UrmSnippet body) throws UndeclaredVariableException {
        int rv = symbols.registerOf(v);
        int rw = symbols.registerOf(w);
        int a = copyOfV();
        int b = copyOfW();

        String test = newLabel("test");
        String compare = newLabel("compare");
        String aIsZero = newLabel("aIsZero");
        String loopBody = newLabel("body");
        String end = newLabel("end");

        return new UrmSnippet()
                .label(test)
                .append(copy(a, rv))
                .append(copy(b, rw))
                .label(compare)
                .add("if " + R(a) + " == 0 goto " + aIsZero)
                .add("if " + R(b) + " == 0 goto " + loopBody)
                .add(R(a) + "--")
                .add(R(b) + "--")
                .add("goto " + compare)
                .label(aIsZero)
                .add("if " + R(b) + " == 0 goto " + end)
                .label(loopBody)
                .append(body)
                .add("goto " + test)
                .label(end);
    }

    private int copyOfV() {
        return symbols.firstFreeRegister();
    }

    private int copyOfW() {
        return symbols.firstFreeRegister() + 1;
    }
}