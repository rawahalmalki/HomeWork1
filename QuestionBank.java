import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    public static List<Card> getQuestions() {
        List<Card> questions = new ArrayList<>();

        questions.add(new Card("Java is an object-oriented language.", true));
        questions.add(new Card("TypeScript is the same as Java.", false));
        questions.add(new Card("2 + 2 = 5", false));
        questions.add(new Card("The earth is round.", true));

        return questions;
    }
}
