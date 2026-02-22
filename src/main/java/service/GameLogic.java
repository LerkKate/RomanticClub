package service;


import model.GameState;
import model.Text;

import static model.Text.*;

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
        return Text.texts.get(step);
    }

    /**
     * Метод для увеличения статов
     */
    public static GameState makeStat(GameState gameStat, String choice) {
        if (choice.equals("Реальность")) {
            gameStat.setCunning(gameStat.getCunning() + 1);
            return gameStat;
        }
        if (choice.equals("Воображение")) {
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

        // Три шага при угадывании слова увеличивают оба стата
        if ((gameStat.getCurrentStep() % 2 == 0) && (gameStat.getCurrentStep() > 29) && (gameStat.getCurrentStep() < 43)) {
            if (choice.equals("угадали")) {
                GameLogic.makeStat(gameStat, "Реальность");
                GameLogic.makeStat(gameStat, "Воображение");
                newGameState = gameStat.incrStat(nextStep,
                        textOnStep(nextStep),
                        gameStat.getCunning(),
                        gameStat.getKidness()
                );
                return newGameState;
            }
        }
        // Если текущий шаг четный и не финальный
        if ((gameStat.getCurrentStep() % 2 == 0) && !(gameStat.getCurrentStep() == 46)) {
            //newGameState = gameStat.nextStep(nextStep, textOnStep(nextStep));
            if (gameStat.getCurrentStep() < 28) {
                newGameState = gameStat.nextStepWithPicture(nextStep, textOnStep(nextStep));
            } else {
                newGameState = gameStat.nextStep(nextStep, textOnStep(nextStep));
            }
            return newGameState;

        } else {
            // Если нечетное, то проверяем равно ли последнему, если не равно - выбор стата, если равно - конец игры
            if (gameStat.getCurrentStep() == 46) {
                if (gameStat.getKidness() > gameStat.getCunning()) {
                    newGameState = gameStat.finalStep(finalText.get("Kindness"));
                    newGameState.setPathOfKind(true);
                } else {
                    newGameState = gameStat.finalStep(finalText.get("cunning"));
                }
                return newGameState;
            } else // обработка, если текущий нечетный
            {
                if (choice == null) {
                    newGameState = gameStat.nextStepWithPicture(nextStep, textOnStep(nextStep));
                    return newGameState;
                } else {
                    GameLogic.makeStat(gameStat, choice);
                    if (gameStat.getCurrentStep() < 28) {
                        newGameState = gameStat.incrStat(nextStep, textOnStep(nextStep),
                                gameStat.getCunning(),
                                gameStat.getKidness());
                    } else {
                        newGameState = gameStat.incrStatWithPicture(nextStep,
                                textOnStep(nextStep),
                                gameStat.getCunning(),
                                gameStat.getKidness()
                        );
                    }
                    return newGameState;
                }
            }
        }
    }

    // Метод начала игры
    public static GameState startGame() {
        initialText();
        finalText();
        phrasesMap();
        GameState currentGameStat = GameState.initial();
        return currentGameStat;
    }


    // Метод формирующий путь до изображения/видео
    public static String picturePath(int currentStep) {
        String path;
        path = "/images/meet/" + currentStep + ".jpg";
        return path;
    }

}
