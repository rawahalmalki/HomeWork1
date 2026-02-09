import { Card } from './Card';
export class QuestionBank {

    static getQuestions(): Card[] {
        let questions: Card[] = [];

        questions.push(new Card("Java is an object-oriented language.", true));
        questions.push(new Card("TypeScript is the same as Java.", false));
        questions.push(new Card("2 + 2 = 5", false));
        questions.push(new Card("The earth is round.", true));

        return questions;
    }
}