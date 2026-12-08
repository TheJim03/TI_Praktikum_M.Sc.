import java.util.HashMap;
import java.util.Map;

public class LabelResolver {

    public static String resolve(UrmSnippet code) {
        Map<String, Integer> lineOfLabel = findLabelLines(code);
        StringBuilder urm = new StringBuilder();

        for (String line : code.lines()) {
            if (isLabel(line)) {
                continue;
            }
            urm.append(replaceLabels(line, lineOfLabel)).append("\n");
        }
        return urm.toString();
    }

    private static Map<String, Integer> findLabelLines(UrmSnippet code) {
        Map<String, Integer> lineOfLabel = new HashMap<>();
        int nextInstruction = 1;

        for (String line : code.lines()) {
            if (isLabel(line)) {
                lineOfLabel.put(labelName(line), nextInstruction);
            } else {
                nextInstruction++;
            }
        }
        return lineOfLabel;
    }

    private static String replaceLabels(String instruction, Map<String, Integer> lineOfLabel) {
        int gotoPosition = instruction.indexOf("goto #");
        if (gotoPosition < 0) {
            return instruction;
        }
        String label = instruction.substring(gotoPosition + "goto ".length());
        return instruction.substring(0, gotoPosition) + "goto " + lineOfLabel.get(label);
    }

    private static boolean isLabel(String line) {
        return line.endsWith(":");
    }

    private static String labelName(String line) {
        return line.substring(0, line.length() - 1);
    }
}