import java.util.ArrayList;
import java.util.List;

abstract class FileSystemComponent {
    protected String name;

    public FileSystemComponent(String name) {
        this.name = name;
    }

    public abstract void display(int depth);

    public void add(FileSystemComponent c) {
        throw new UnsupportedOperationException();
    }

    public void remove(FileSystemComponent c) {
        throw new UnsupportedOperationException();
    }

    public FileSystemComponent getChild(int index) {
        throw new UnsupportedOperationException();
    }

    protected String indent(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) sb.append(" ");
        return sb.toString();
    }
}

class FileItem extends FileSystemComponent {
    public FileItem(String name) {
        super(name);
    }

    public void display(int depth) {
        System.out.println(indent(depth) + "- файл: " + name);
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemComponent c) {
        children.add(c);
    }

    public void remove(FileSystemComponent c) {
        children.remove(c);
    }

    public FileSystemComponent getChild(int index) {
        return children.get(index);
    }

    public void display(int depth) {
        System.out.println("=========================");
        System.out.println(indent(depth) + "+ папка: " + name);
        for (FileSystemComponent c : children) {
            c.display(depth + 2);
        }
    }
}

public class FileManager {
    public static void main(String[] args) {
        Directory root = new Directory("Root");
        FileItem f1 = new FileItem("Файл1.txt");
        FileItem f2 = new FileItem("Файл2.txt");

        Directory sub = new Directory("Подпапка");
        FileItem f3 = new FileItem("Документ1.txt");
        FileItem f4 = new FileItem("Фото.png");

        sub.add(f3);
        sub.add(f4);

        root.add(f1);
        root.add(f2);
        root.add(sub);

        System.out.println("=========================");
        System.out.println("Структура файловой системы:");
        root.display(1);
        System.out.println("=========================");
    }
}