import java.util.*;

// =======================
// FACADE PART
// =======================

// Subsystems
class TV {
    void on() { System.out.println("TV ON"); }
    void off() { System.out.println("TV OFF"); }
    void setChannel(int ch) { System.out.println("Channel: " + ch); }
}

class AudioSystem {
    void on() { System.out.println("Audio ON"); }
    void off() { System.out.println("Audio OFF"); }
    void setVolume(int v) { System.out.println("Volume: " + v); }
}

class DVDPlayer {
    void play() { System.out.println("DVD Playing"); }
    void stop() { System.out.println("DVD Stopped"); }
}

class GameConsole {
    void on() { System.out.println("Console ON"); }
    void startGame() { System.out.println("Game Started"); }
}

// Facade
class HomeTheaterFacade {
    private TV tv = new TV();
    private AudioSystem audio = new AudioSystem();
    private DVDPlayer dvd = new DVDPlayer();
    private GameConsole game = new GameConsole();

    void watchMovie() {
        System.out.println("\n--- Watch Movie ---");
        tv.on();
        tv.setChannel(1);
        audio.on();
        audio.setVolume(10);
        dvd.play();
    }

    void playGame() {
        System.out.println("\n--- Play Game ---");
        tv.on();
        game.on();
        game.startGame();
    }

    void listenMusic() {
        System.out.println("\n--- Listen Music ---");
        tv.on();
        audio.on();
        audio.setVolume(15);
    }

    void setVolume(int v) {
        audio.setVolume(v);
    }

    void offAll() {
        System.out.println("\n--- OFF ALL ---");
        tv.off();
        audio.off();
        dvd.stop();
    }
}


// =======================
// COMPOSITE PART
// =======================

// Component
abstract class FileSystemComponent {
    String name;

    FileSystemComponent(String name) {
        this.name = name;
    }

    abstract void display(String indent);
    abstract int getSize();
}

// Leaf (File)
class File extends FileSystemComponent {
    int size;

    File(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + ")");
    }

    @Override
    int getSize() {
        return size;
    }
}

// Composite (Directory)
class Directory extends FileSystemComponent {
    List<FileSystemComponent> children = new ArrayList<>();

    Directory(String name) {
        super(name);
    }

    void add(FileSystemComponent component) {
        if (!children.contains(component)) {
            children.add(component);
        } else {
            System.out.println("Already exists: " + component.name);
        }
    }

    void remove(FileSystemComponent component) {
        if (children.contains(component)) {
            children.remove(component);
        } else {
            System.out.println("Not found: " + component.name);
        }
    }

    @Override
    void display(String indent) {
        System.out.println(indent + "Directory: " + name);
        for (FileSystemComponent c : children) {
            c.display(indent + "  ");
        }
    }

    @Override
    int getSize() {
        int total = 0;
        for (FileSystemComponent c : children) {
            total += c.getSize();
        }
        return total;
    }
}


// =======================
// MAIN (CLIENT)
// =======================

public class Main {
    public static void main(String[] args) {

        // -------- FACADE TEST --------
        HomeTheaterFacade home = new HomeTheaterFacade();

        home.watchMovie();
        home.setVolume(20);
        home.playGame();
        home.listenMusic();
        home.offAll();


        // -------- COMPOSITE TEST --------
        System.out.println("\n========================\n");

        Directory root = new Directory("Root");

        File file1 = new File("file1.txt", 100);
        File file2 = new File("file2.txt", 200);

        Directory folder1 = new Directory("Folder1");
        Directory folder2 = new Directory("Folder2");

        folder1.add(new File("file3.txt", 300));
        folder2.add(new File("file4.txt", 400));

        root.add(file1);
        root.add(file2);
        root.add(folder1);
        root.add(folder2);

        root.display("");
        System.out.println("Total size: " + root.getSize());
    }
}