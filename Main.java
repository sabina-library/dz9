import java.util.*;

class TV {
    public void on() { System.out.println("TV ON"); }
    public void off() { System.out.println("TV OFF"); }
    public void setChannel(int channel) { System.out.println("TV Channel: " + channel); }
}

class AudioSystem {
    private int volume = 10;
    public void on() { System.out.println("AudioSystem ON"); }
    public void off() { System.out.println("AudioSystem OFF"); }
    public void setVolume(int v) { volume = v; System.out.println("Volume: " + volume); }
}

class DVDPlayer {
    public void play() { System.out.println("DVD Playing"); }
    public void pause() { System.out.println("DVD Paused"); }
    public void stop() { System.out.println("DVD Stopped"); }
}

class GameConsole {
    public void on() { System.out.println("Console ON"); }
    public void startGame() { System.out.println("Game Started"); }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    public void watchMovie() {
        tv.on();
        tv.setChannel(1);
        audio.on();
        audio.setVolume(20);
        dvd.play();
    }

    public void playGame() {
        tv.on();
        audio.on();
        console.on();
        console.startGame();
    }

    public void listenMusic() {
        tv.on();
        audio.on();
        audio.setVolume(25);
    }

    public void setVolume(int v) {
        audio.setVolume(v);
    }

    public void systemOff() {
        dvd.stop();
        audio.off();
        tv.off();
    }
}

abstract class FileSystemComponent {
    protected String name;
    public FileSystemComponent(String name) { this.name = name; }
    public abstract void display(String indent);
    public abstract int getSize();
}

class File extends FileSystemComponent {
    private int size;

    public File(String name, int size) {
        super(name);
        this.size = size;
    }

    public void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + ")");
    }

    public int getSize() {
        return size;
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> components = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    public void add(FileSystemComponent component) {
        if (!components.contains(component)) {
            components.add(component);
        }
    }

    public void remove(FileSystemComponent component) {
        if (components.contains(component)) {
            components.remove(component);
        }
    }

    public void display(String indent) {
        System.out.println(indent + "Directory: " + name);
        for (FileSystemComponent c : components) {
            c.display(indent + "  ");
        }
    }

    public int getSize() {
        int total = 0;
        for (FileSystemComponent c : components) {
            total += c.getSize();
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {

        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade home = new HomeTheaterFacade(tv, audio, dvd, console);

        home.watchMovie();
        home.setVolume(15);
        home.systemOff();

        home.playGame();

        Directory root = new Directory("Root");
        Directory docs = new Directory("Documents");
        Directory pics = new Directory("Pictures");

        File f1 = new File("resume.pdf", 120);
        File f2 = new File("photo.jpg", 200);
        File f3 = new File("notes.txt", 80);

        docs.add(f1);
        docs.add(f3);
        pics.add(f2);

        root.add(docs);
        root.add(pics);

        root.display("");
        System.out.println("Total size: " + root.getSize());
    }
}