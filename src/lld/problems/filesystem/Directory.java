package lld.problems.filesystem;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Directory extends FileSystemNode {
    private final Map<String, FileSystemNode> children = new HashMap<>();

    public Directory(String name) {
        super(name);
    }

    // FileSystem adds only newly created files and directories.
    void addChild(FileSystemNode node) {
        if (children.containsKey(node.getName())) {
            throw new IllegalArgumentException("Name already exists: " + node.getName());
        }
        children.put(node.getName(), node);
        node.setParent(this);
    }

    public FileSystemNode getChild(String name) {
        return children.get(name);
    }

    void removeChild(String name) {
        FileSystemNode child = children.remove(name);
        if (child != null) {
            child.setParent(null);
        }
    }

    public List<String> listNames() {
        return List.copyOf(children.keySet());
    }

    public boolean isEmpty() {
        return children.isEmpty();
    }

    @Override
    public int getSize() {
        int size = 0;
        for (FileSystemNode child : children.values()) {
            size += child.getSize();
        }
        return size;
    }
}
