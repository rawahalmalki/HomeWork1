export class Card {
    private questionText: string;
    private correctAnswer: boolean;
    private userAnswer: boolean | null;

    constructor(questionText: string, correctAnswer: boolean) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.userAnswer = null;
    }

    public answer(userAnswer: boolean): void {
        this.userAnswer = userAnswer;
    }

    public wasUserCorrect(): boolean {
        if (this.userAnswer === null) return false;
        return this.userAnswer === this.correctAnswer;
    }

    public toString(): string {
        return this.questionText;
    }
}
