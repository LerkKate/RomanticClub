package model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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


    public static GameState initial() {
        return GameState.builder()
                .currentStep(0)
                .kindness(0)
                .cunning(0)
                .message(Text.texts.get(0))
                .gameOver(false)
                .pathOfKind(false)
                .build();
    }

    public GameState nextStep(int step, String msg) {
        setCurrentStep(step);
        setMessage(msg);
        return this;
    }


    public GameState incrStat(int step, String msg, int cunning, int kindness) {
        setCurrentStep(step);
        setMessage(msg);
        setKidness(kindness);
        setCunning(cunning);
        return this;
    }

    public GameState finalStep(String msg) {
        return GameState.builder()
                .currentStep(7)
                .message(msg)
                .gameOver(true)
                .build();
    }


    public int getKidness() {
        return kindness;
    }

    public void setKidness(int cindness) {
        this.kindness = cindness;
    }
}
