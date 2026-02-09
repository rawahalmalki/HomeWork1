
public class Card {
    private String questionText;
    private boolean correctAnswer; 
    private Boolean userAnswer;    

    public Card(String questionText, boolean correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.userAnswer = null;
    }

    public boolean getCorrectAnswer() {
    return correctAnswer;
    }

    public String getQuestionText() {
        return toString();
    }

    public void answer(boolean userAnswer) {
        this.userAnswer = userAnswer;
    }

    public boolean wasUserCorrect() {
    if (userAnswer == null) return false;   // المستخدم ما جاوب
    return userAnswer.equals(correctAnswer);
}


    @Override
    public String toString() {
        return questionText ;
    }
}