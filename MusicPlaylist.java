import java.util.*;
import java.io.*;


public class MusicPlaylist {

    private static final String INDENT = "    "; 
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        Queue<String> playlist = new LinkedList<>();
        Stack<String> history = new Stack<>();

        System.out.println("Welcome to the CSE 122 Music Playlist!");

        while (true) {
            printMenu();
            String choice = console.nextLine().trim();

            if (choice.length() == 0) {
                continue;
            }

            String cmd = choice.toLowerCase();

            if (cmd.equals("q")) {
                return; 
            } else if (cmd.equals("a")) {
                addSong(console, playlist);
            } else if (cmd.equals("p")) {
                playSong(playlist, history);
            } else if (cmd.equals("h")) {
                printHistory(history);
            } else if (cmd.equals("v")) {
                viewPlaylist(playlist);
            } else if (cmd.equals("c")) {
                clearHistory(history);
            } else if (cmd.equals("d")) {
                deleteFromHistory(console, history);
            }

        }
    }



    private static void printMenu() {
        System.out.println();
        System.out.println("(A) Add song");
        System.out.println("(P) Play song");
        System.out.println("(H) Print history");
        System.out.println("(V) View playlist");
        System.out.println("(C) Clear history");
        System.out.println("(D) Delete from history");
        System.out.println("(Q) Quit");
        System.out.println();
        System.out.print("Enter your choice: ");
    }


    private static void addSong(Scanner console, Queue<String> playlist) {
        System.out.print("Enter song name: ");
        String song = console.nextLine();
        playlist.add(song);
        System.out.println("Successfully added " + song);
    }


    private static void playSong(Queue<String> playlist, Stack<String> history) {
        if (playlist.isEmpty()) {
            throw new IllegalStateException();
        }

        String song = playlist.remove();
        System.out.println("Playing song: " + song);
        history.push(song);
    }

    private static void printHistory(Stack<String> history) {
        if (history.isEmpty()) {
            throw new IllegalStateException();
        }
        Stack<String> temp = new Stack<>();
        while (!history.isEmpty()) {
            String song = history.pop();
            System.out.println(INDENT + song); 
            temp.push(song);
        }

        while (!temp.isEmpty()) {
            history.push(temp.pop());
        }
    }



    private static void viewPlaylist(Queue<String> playlist) {
        if (playlist.isEmpty()) {
            throw new IllegalStateException();
        }

        int n = playlist.size();
        for (int i = 0; i < n; i++) {
            String song = playlist.remove();
            System.out.println(INDENT + song); 
            playlist.add(song); 
        }
    }



    private static void clearHistory(Stack<String> history) {
        history.clear();
    }



    private static void deleteFromHistory(Scanner console, Stack<String> history) {

        System.out.println("A positive number will delete from recent history.");
        System.out.println("A negative number will delete from the beginning of history.");
        System.out.print("Enter number of songs to delete: ");

        int num = Integer.parseInt(console.nextLine().trim());


        if (num == 0) {
            return;
        }

        int count = Math.abs(num);

        if (history.size() < count) {
            throw new IllegalArgumentException();
        }

        if (num > 0) {

            for (int i = 0; i < count; i++) {
                history.pop();
            }
        } else {

            Stack<String> temp = new Stack<>();

            while (!history.isEmpty()) {
                temp.push(history.pop()); 
            }

            for (int i = 0; i < count; i++) {
                temp.pop();
            }

            while (!temp.isEmpty()) {
                history.push(temp.pop()); 
            }
        }
    }
}