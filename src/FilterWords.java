import java.util.Arrays;
import java.util.List;

public class FilterWords {

    public void printWordsStartingWithConsonant(List<String> words) {

        String vowels = "აეიოუ";

        for (String word : words) {

            if (!vowels.contains(word.substring(0, 1))) {
                System.out.println(word);
            }
        }
    }

    public static void main(String[] args) {

        List<String> words = Arrays.asList(
                "მალტა",
                "შრი-ლანკა",
                "ამსტერდამი",
                "ვენა"

        );

        FilterWords filter = new FilterWords();

        filter.printWordsStartingWithConsonant(words);
    }
}