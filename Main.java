import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
         RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();
        List<Card> questions = QuestionBank.getQuestions();
        Scanner scanner = new Scanner(System.in);
        List<Card> originalOrder = new ArrayList<>(questions);


        for (Card q : questions) {
            System.out.println("\nQuestion: " + q.getQuestionText());
            System.out.print("Your answer (T/F): ");

            String input = scanner.nextLine().trim().toUpperCase();

      
            boolean userAnswer;
            if (input.equals("T")) {
                userAnswer = true;
            } else if (input.equals("F")) {
                userAnswer = false;
            } else {
                System.out.println(" Invalid input, please enter T or F.");
                continue; 
            }

            
            q.answer(userAnswer);

            
            if (q.wasUserCorrect()) {
                System.out.println(" Correct!");
                sorter.addCorrect(q);
            } else {
                System.out.println(" Wrong!");
                 sorter.addWrong(q);
            }
        }
        
        List<Card> reordered = sorter.organize(questions);
        System.out.println("\n=== Order after last round (Wrong first) ===");
         for (int i = 0; i < reordered.size(); i++) {
              Card c = reordered.get(i);

             int originalIndex = originalOrder.indexOf(c) + 1; 
             String status = c.wasUserCorrect() ? "Correct" :  "Wrong";

             System.out.println(
            (i + 1) + ". Q " + originalIndex + " " + status
             );
          }


           scanner.close();
        }
        
    }

