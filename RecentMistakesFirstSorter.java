import java.util.ArrayList;
import java.util.List;

public class RecentMistakesFirstSorter implements CardOrganizer {
        List<Card> wrong = new ArrayList<>();
        List<Card> correct = new ArrayList<>();
        
        public void addWrong(Card card) {
        wrong.add(card);
    }

    public void addCorrect(Card card) {
        correct.add(card);
    }

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> result = new ArrayList<>();
        result.addAll(wrong);
        result.addAll(correct);
        return result;
    }
}
    


