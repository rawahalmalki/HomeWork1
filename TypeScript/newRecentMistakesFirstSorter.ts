import { Card } from './Card';
import { CardOrganizer } from './CardOrganizer';

export class newRecentMistakesFirstSorter implements CardOrganizer {
    wrong: Card[] = [];
    correct: Card[] = [];

    addWrong(card: Card): void {
        this.wrong.push(card);
    }

    addCorrect(card: Card): void {
        this.correct.push(card);
    }

    organize(cards: Card[]): Card[] {
        let result: Card[] = [];
        result.push(...this.wrong);
        result.push(...this.correct);
        return result;
    }
}