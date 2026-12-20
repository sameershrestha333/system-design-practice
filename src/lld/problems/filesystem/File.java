package lld.problems.filesystem;

public class File extends FileSystemNode {

    private String content = "";

    public File(String name) {
        super(name);
    }

    @Override
    public int getSize() {
        return content.length();
    }

    public String read() {
        return content;
    }

    public void write(String content) {
        if (content == null) {
            throw new IllegalArgumentException("File content cannot be null");
        }
        this.content = content;
    }
}
