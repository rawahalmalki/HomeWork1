import { Card } from './Card';
import { QuestionBank } from './QuestionBank';
import { newRecentMistakesFirstSorter } from './newRecentMistakesFirstSorter';
import * as readline from 'readline';

export class Main {
    public static async runQuiz() {
        const sorter = new newRecentMistakesFirstSorter();
        const questions: Card[] = QuestionBank.getQuestions();
        const originalOrder: Card[] = [...questions];

        const rl = readline.createInterface({
            input: process.stdin,
            output: process.stdout
        });

        const ask = (q: string) =>
            new Promise<string>(resolve => rl.question(q, resolve));

        for (let i = 0; i < questions.length; i++) {
            const q = questions[i];
            let input = "";

            while (true) {
                input = (await ask(`\nQ${i + 1}: ${q.toString()} (T/F): `))
                    .trim()
                    .toUpperCase();

                if (input === "T" || input === "F") break;
                console.log("just enter F or T");
            }

            const userAnswer = input === "T";
            q.answer(userAnswer);

            if (q.wasUserCorrect()) {
                console.log(" Correct!");
                sorter.addCorrect(q);
            } else {
                console.log(" Wrong!");
                sorter.addWrong(q);
            }
        }

        rl.close();

        const reordered = sorter.organize(questions);

        console.log("\n=== Order after last round (Wrong first) ===");
        for (let i = 0; i < reordered.length; i++) {
            const c = reordered[i];
            const originalIndex = originalOrder.indexOf(c) + 1;
            const status = c.wasUserCorrect() ? "Correct" : "Wrong";

            console.log(
                `${i + 1}. Q${originalIndex}: "${c.toString()}" -> ${status}`
            );
        }
    }
}

Main.runQuiz();
