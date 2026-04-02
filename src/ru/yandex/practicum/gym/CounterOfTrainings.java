package ru.yandex.practicum.gym;

import java.util.Objects;

public class CounterOfTrainings {
    private Coach coach;
    private int trainingCount;

    public CounterOfTrainings(Coach coach, int trainingCount) {
        this.coach = coach;
        this.trainingCount = trainingCount;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainingCount() {
        return trainingCount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CounterOfTrainings that = (CounterOfTrainings) o;
        return getTrainingCount() == that.getTrainingCount() && Objects.equals(getCoach(), that.getCoach());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCoach(), getTrainingCount());
    }

    @Override
    public String toString() {
        return "У тренера " + coach.getSurname() + " " + coach.getName() + " " + coach.getMiddleName() + " "
                + trainingCount + " тренировки";
    }
}
