package Model;

public class Tag {
    String name;

    public Tag(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + "\n";
    }
}
