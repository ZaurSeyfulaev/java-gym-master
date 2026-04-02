package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek dayOfWeek = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingTreeMap = timetable.get(dayOfWeek);
        if (trainingTreeMap == null) {
            trainingTreeMap = new TreeMap<>();
            timetable.put(dayOfWeek, trainingTreeMap);
        }

        ArrayList<TrainingSession> trainingSessions = trainingTreeMap.get(timeOfDay);

        if (trainingSessions == null) {
            trainingSessions = new ArrayList<>();
            trainingTreeMap.put(timeOfDay, trainingSessions);
        }
        trainingSessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingTreeMap = timetable.get(dayOfWeek);
        if (trainingTreeMap == null) return new ArrayList<>();
        List<TrainingSession> trainingSessions = new ArrayList<>();
        for (ArrayList<TrainingSession> trainingSessionArrayList : trainingTreeMap.values()) {
            trainingSessions.addAll(trainingSessionArrayList);
        }
        return trainingSessions;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> trainingSessions = timetable.get(dayOfWeek);
        if (trainingSessions == null) {
            return new ArrayList<>();
        } else if (trainingSessions.get(timeOfDay) == null) {
            return new ArrayList<>();
        }
        return trainingSessions.get(timeOfDay);
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> countMap = new HashMap<>();
        for (DayOfWeek dayOfWeek : timetable.keySet()) {
            List<TrainingSession> trainingSessions = getTrainingSessionsForDay(dayOfWeek);
            for (TrainingSession trainingSession : trainingSessions) {
                Coach coach = trainingSession.getCoach();
                if (countMap.containsKey(coach)) {
                    countMap.put(coach, countMap.get(coach) + 1);
                } else {
                    countMap.put(coach, 1);
                }
            }
        }
        List<CounterOfTrainings> counterOfTrainings = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : countMap.entrySet()) {
            CounterOfTrainings counterOfTraining = new CounterOfTrainings(entry.getKey(), entry.getValue());
            counterOfTrainings.add(counterOfTraining);
        }
        return sortByCountDesc(counterOfTrainings).reversed();
    }

    private List<CounterOfTrainings> sortByCountDesc(List<CounterOfTrainings> counterOfTrainings) {
        List<CounterOfTrainings> sortedCounterOfTrainings = new ArrayList<>(counterOfTrainings);
        sortedCounterOfTrainings.sort(new Comparator<CounterOfTrainings>() {

            @Override
            public int compare(CounterOfTrainings o1, CounterOfTrainings o2) {
                return Integer.compare(o1.getTrainingCount(), o2.getTrainingCount());
            }
        });
        return sortedCounterOfTrainings;
    }
}
