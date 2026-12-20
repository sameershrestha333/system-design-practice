package lld.problems.filesystem;

import java.util.List;

// Manages file system operations using absolute paths
public class FileSystem {
    private final Directory root = new Directory("/");

    public void mkdir(String path) {
        create(path, true);
    }

    public void createFile(String path) {
        create(path, false);
    }

    // Common logic for creating files and directories
    private void create(String path, boolean isDirectory) {
        validatePath(path);

        if (path.endsWith("/")) {
            throw new IllegalArgumentException("Missing name");
        }

        int index = path.lastIndexOf('/');

        String parentPath = index == 0
                ? "/"
                : path.substring(0, index);

        String name = path.substring(index + 1);

        Directory parent = getDirectory(parentPath);

        if (isDirectory) {
            parent.addChild(new Directory(name));
        } else {
            parent.addChild(new File(name));
        }
    }

    public void write(String path, String content) {
        getFile(path).write(content);
    }

    public String read(String path) {
        return getFile(path).read();
    }

    public List<String> ls(String path) {
        return getDirectory(path).listNames();
    }

    public int getSize(String path) {
        return resolvePath(path).getSize();
    }

    public void delete(String path, boolean recursive) {
        FileSystemNode node = resolvePath(path);

        if (node == root) {
            throw new IllegalArgumentException("Cannot delete root");
        }

        if (node instanceof Directory directory
                && !recursive
                && !directory.isEmpty()) {
            throw new IllegalStateException("Directory is not empty");
        }

        node.getParent().removeChild(node.getName());
    }

    // Traverse from root to find the file or directory
    private FileSystemNode resolvePath(String path) {
        validatePath(path);

        if (path.equals("/")) {
            return root;
        }

        String[] parts = path.substring(1).split("/");

        FileSystemNode current = root;

        for (String part : parts) {
            if (!(current instanceof Directory directory)) {
                throw new IllegalArgumentException(
                        "Not a directory: " + current.getName());
            }

            current = directory.getChild(part);

            if (current == null) {
                throw new IllegalArgumentException("Path not found: " + path);
            }
        }

        return current;
    }

    private File getFile(String path) {
        FileSystemNode node = resolvePath(path);

        if (node instanceof File file) {
            return file;
        }

        throw new IllegalArgumentException("Not a file: " + path);
    }

    private Directory getDirectory(String path) {
        FileSystemNode node = resolvePath(path);

        if (node instanceof Directory directory) {
            return directory;
        }

        throw new IllegalArgumentException("Not a directory: " + path);
    }

    private void validatePath(String path) {
        if (path == null || !path.startsWith("/")) {
            throw new IllegalArgumentException("Invalid path: " + path);
        }
    }
}