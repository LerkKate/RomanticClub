package model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static service.GameLogic.picturePath;

/**
 * Модель состояния игры.
 * <p>
 * Lombok аннотации:
 *
 * @Data - генерирует геттеры, сеттеры, toString, equals и hashCode
 * @Builder - реализует паттерн Builder для удобного создания объектов
 * @NoArgsConstructor - конструктор без аргументов
 * @AllArgsConstructor - конструктор со всеми аргументами
 * <p>
 * Хранит текущее состояние игры, включая:
 * - текущий шаг
 * - сообщение для пользователя
 * - флаги завершения игры и победы
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GameState {
    public int currentStep;
    public String message;
    public boolean gameOver;
    public boolean pathOfKind;
    public int kindness;
    public int cunning;
    public boolean meet;
    public boolean labirint;
    public String pathImage;


    public static GameState initial() {
        return GameState.builder()
                .currentStep(0)
                .kindness(0)
                .cunning(0)
                .message(Text.texts.get(0))
                .gameOver(false)
                .pathOfKind(false)
                .meet(false)
                .pathImage(null)
                .labirint(false)
                .build();
    }

    public GameState nextStep(int step, String msg) {
        setCurrentStep(step);
        setMessage(msg);
        setMeet(false);
        return this;
    }

    public GameState nextStepWithPicture(int step, String msg) {
        setCurrentStep(step);
        setMessage(msg);
        setMeet(true);
        setPathImage(picturePath(step));
        return this;
    }

    public GameState incrStatWithPicture(int step, String msg, int cunning, int kindness) {
        setCurrentStep(step);
        setMessage(msg);
        setMeet(true);
        setPathImage(picturePath(step));
        setKidness(kindness);
        setCunning(cunning);
        return this;
    }

    public GameState incrStat(int step, String msg, int cunning, int kindness) {
        setCurrentStep(step);
        setMessage(msg);
        setKidness(kindness);
        setCunning(cunning);
        return this;
    }

//    public GameState labirintGame(int step, String msg)
//    {}

    public GameState finalStep(String msg) {
        return GameState.builder()
                .currentStep(35)
                .message(msg)
                .gameOver(true)
                .build();
    }


    public int getKidness() {
        return kindness;
    }

    public void setKidness(int kindness) {
        this.kindness = kindness;
    }
}
