package lld.problems.filesystem;

// Component — common properties and behavior for files and directories
public abstract class FileSystemNode {
    private final String name;
    private Directory parent;

    public abstract int getSize();

    protected FileSystemNode(String name) {
        this.name = name;
    }

    public Directory getParent() {
        return parent;
    }

    public String getName() {
        return name;
    }

    void setParent(Directory parent) {
        this.parent = parent;
    }
}
