import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private ArrayList<String> words;

    public UserInterface(Scanner input) {
        this.scanner = input;
        this.words = new ArrayList<String>();
    }
    public void start() {
        while (true) {
            System.out.println("Enter a word: ");
            String word = scanner.nextLine();
            //Test variable for now
            if(duplicateWord(word)) {
                System.out.println("You entered the same word twice");
                for (String x : words) {
                    System.out.println(x);
                }
                break;
            }
            this.words.add(word);
        }
    }
    private boolean duplicateWord(String word) {
        return this.words.contains(word);
        }
    }
//add code to this method so that when you enter the same word twice, it tells you "you entered the same word twice"
//then print all the words
