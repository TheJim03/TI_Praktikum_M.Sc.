import java.util.ArrayList;
import java.util.List;

public class UrmSnippet {

    private final List<String> lines = new ArrayList<>();

    public UrmSnippet add(String instruction) {
        lines.add(instruction);
        return this;
    }

    public UrmSnippet label(String name) {
        lines.add(name + ":");
        return this;
    }

    public UrmSnippet append(UrmSnippet other) {
        lines.addAll(other.lines);
        return this;
    }

    public List<String> lines() {
        return lines;
    }

    @Override
    public String toString() {
        return String.join("\n", lines);
    }
}