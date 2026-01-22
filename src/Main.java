import javax.annotation.processing.SupportedAnnotationTypes;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


private String sonnetText = "Two households, both alike in dignity, " +
        " In fair Verona, where we lay our scene," +
        " From ancient grudge break to new mutiny," +
        " Where civil blood makes civil hands unclean." +
        " From forth the fatal loins of these two foes" +
        " A pair of star-cross'd lovers take their life;" +
        " Whose misadventured piteous overthrows " +
        " Do with their death bury their parents' strife." +
        " The fearful passage of their death-mark'd love," +
        " And the continuance of their parents' rage, " +
        "Which, but their children's end, nought could remove," +
        " Is now the two hours' traffic of our stage; " +
        "The which if you with patient ears attend, " +
        "What here shall miss, our toil shall strive to mend. ";

//these are all letters or characters that can appear in a word before it ends. "-" and "'" are included in the case of words like "star-cross'd"
public static int numOfSuccesses;
public static int numOfFailures;
static Scanner scanner = new Scanner(System.in);
ArrayList<String> sonnetArr = new ArrayList<String>();

public boolean isEndOfWord(char c) {

    return !(Character.isLetter(c) || c == '\'' || c == '-');
}

public ArrayList<String> sonnetArrayList(String sonnetExample) {
    ArrayList<String> sonnetArrExample = new ArrayList<String>();
    String currentWord = "";

    for (int i = 0; i < sonnetExample.length(); i++) {
        char c = sonnetExample.charAt(i);
        if (!isEndOfWord(c)) {
            currentWord = currentWord + c;
        } else {
            if (!currentWord.equals("")) {
                sonnetArrExample.add(currentWord);
                currentWord = "";
            }
        }
    }
    return sonnetArrExample;
}

public String pickRandomWord(ArrayList<String> example) {
    if (example.isEmpty()) {
        System.out.println("Empty or incoherent text");
        return null; // avoid crash
    }

    Random rand = new Random();
    int randomIndex = rand.nextInt(example.size());
    return example.get(randomIndex);
}

public void runSonnetGuesser(String sonnetText) {
    String currentWord = "";
    String chosenWord = pickRandomWord(sonnetArrayList(sonnetText));

    if (chosenWord == null) {
        return;
    }

    // count how many times chosenWord appears
    int totalOccurrences = 0;
    for (String w : sonnetArrayList(sonnetText)) {
        if (w.equals(chosenWord)) {
            totalOccurrences++;
        }
    }

    // pick which occurrence we want (1st, 2nd, etc.)
    int targetOccurrence = (int) (Math.random() * totalOccurrences) + 1;
    int currentOccurrence = 0;

    for (int i = 0; i < sonnetText.length(); i++) {
        char c = sonnetText.charAt(i);
        if (!isEndOfWord(c)) {
            currentWord = currentWord + c;
        }

        else {

            if (currentWord.equals(chosenWord)) {
                currentOccurrence++;

                // NOT the chosen occurrence → print normally
                if (currentOccurrence != targetOccurrence) {
                    System.out.print(currentWord);
                    currentWord = "";
                    System.out.print(c);
                    continue;
                }

                for (int j = 0; j < chosenWord.length(); j++) {
                    System.out.print("_");
                }
                System.out.println();

                System.out.print("Enter the next word: ");      // Prompt the user

                if (!scanner.hasNext()) {
                    System.out.println("(No input provided — ending test)");
                    return;
                }
                String userInput = scanner.next();
                System.out.println("You entered: " + userInput);

                if (userInput.equals(chosenWord)) {
                    numOfSuccesses++;
                    System.out.println("Correct! Number of successes: " + numOfSuccesses);
                    currentWord = "";
                    return;
                }
                else {
                    numOfFailures++;
                    System.out.println("You were incorrect. Number of failures: " + numOfFailures);
                    currentWord = "";
                    return;
                }

            }
            else {
                System.out.print(currentWord);
                currentWord = "";
            }
            System.out.print(c); // print the punctuation or space
        }
    }
}


void main() {
    while (numOfFailures < 3 && numOfSuccesses < 3) {
        runSonnetGuesser(sonnetText);
    }

    if (numOfSuccesses == 3) {
        System.out.println("You win!");
    } else if (numOfFailures == 3) {
        System.out.println("You lose!");
    }
    System.out.println("Game over!");

    //Tests

    numOfFailures = 0;
    numOfSuccesses = 0;

    String test1 = "Two households both alike";
    runSonnetGuesser(test1);

    String test2 = ""; //will not try to run the game
    runSonnetGuesser(test2);

    String test3 = "     ";
    runSonnetGuesser(test3);

    String test4 = ",.!?;:";
    runSonnetGuesser(test4);

    String test5 = "-'-'-'";
    runSonnetGuesser(test5);

    String test6 = "Hello, world! This-is a test.";
    runSonnetGuesser(test6);

    String test7 = "star-cross'd lovers";
    runSonnetGuesser(test7);

    String test8 = "One two three four five six seven eight nine ten eleven twelve thirteen fourteen fifteen";
    runSonnetGuesser(test8);

    String test9 = "love love love love love"; //will pick any of them, it will be unique
    runSonnetGuesser(test9);

    String test10 = "Romeo romeo ROMEO"; //compare case accuracy
    runSonnetGuesser(test10);

    String test11 = "Fair is foul and foul is fair"; //can pick either one and not just the first instance
    runSonnetGuesser(test11);

    scanner.close();

}
