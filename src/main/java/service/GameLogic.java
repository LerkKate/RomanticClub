package service;

import model.GameState;
import model.Text;

import static model.Text.finalText;
import static model.Text.initialText;

public class GameLogic {
    /**
     * Логика:
     * Каждый шаг изменяет объект статуса игры
     * на шаге 1 у нас есть выбор, который дает либо один стат, либо другой
     * На шаге 2: только текст.
     * На шаге 3: Следующий выбор, который будет давать либо один стат, либо другой
     * На шаге 4: только текст.
     * на шаге 5: Следующий выбор, который будет давать либо один стат, либо другой
     * на шаге 6: только текст.
     * на шаге 7: Текст в зависимости от кол-ва статов
     *
     */


    /**
     * Метод для определения текста
     */
    public static String textOnStep(int step) {
        String viewText;
        switch (step) {
            case 1:
                viewText = Text.texts.get(1);
                break;
            case 2:
                viewText = Text.texts.get(2);
                break;
            case 3:
                viewText = Text.texts.get(3);
                break;
            case 4:
                viewText = Text.texts.get(4);
                break;
            case 5:
                viewText = Text.texts.get(5);
                break;
            case 6:
                viewText = Text.texts.get(6);
                break;
            default:
                viewText = "Не задан текст!!!";
                break;
        }
        return viewText;
    }

    /**
     * Метод для увеличения статов
     */
    public static GameState makeStat(GameState gameStat, String choice) {
        if (choice.equals("Хитрость")) {
            gameStat.setCunning(gameStat.getCunning() + 1);
            return gameStat;
        }
        if (choice.equals("Доброта")) {
            gameStat.setKidness(gameStat.getKidness() + 1);
            return gameStat;
        } else {
            return gameStat;
        }
    }


    /**
     * Основной метод шага
     */
    public static GameState newStep(GameState gameStat, String choice) {
        GameState newGameState;
        int nextStep = gameStat.getCurrentStep() + 1;

        // Если четное - только текст
        if ((gameStat.getCurrentStep() % 2 == 0) && !(gameStat.getCurrentStep() == 6)) {
            newGameState = gameStat.nextStep(nextStep, textOnStep(nextStep));
            return newGameState;

        } else {
            // Если нечетное, то проверяем равно ли 6, если не равно - выбор стата, если равно - конец игры
            if (gameStat.getCurrentStep() == 6) {
                if (gameStat.getKidness() > gameStat.getCunning()) {
                    newGameState = gameStat.finalStep(finalText.get("Kindness"));
                    newGameState.setPathOfKind(true);
                } else {
                    newGameState = gameStat.finalStep(finalText.get("cunning"));
                }
                return newGameState;
            } else {
                GameLogic.makeStat(gameStat, choice);
                newGameState = gameStat.incrStat(nextStep,
                        textOnStep(nextStep),
                        gameStat.getCunning(),
                        gameStat.getKidness()
                );
                return newGameState;
            }

        }
    }

    // Метод начала игры
    public static GameState startGame() {
        initialText();
        finalText();
        GameState currentGameStat = GameState.initial();
        return currentGameStat;
    }

}
