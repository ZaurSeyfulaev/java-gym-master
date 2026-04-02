package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        //Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        assertEquals(new ArrayList<>(), timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY));
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));
        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);
        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        assertEquals(2, timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).size());
        assertEquals(new TimeOfDay(13, 00), timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY)
                .get(0).getTimeOfDay());
        assertEquals(new TimeOfDay(20, 00), timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY)
                .get(1).getTimeOfDay());
        // Проверить, что за вторник не вернулось занятий
        assertEquals(new ArrayList<>(), timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY)
                , "Нет тренировок во вторник");
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY
                , new TimeOfDay(13, 0)).size());
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        assertEquals(new ArrayList<>(), timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY
                , new TimeOfDay(14, 0)));
    }

    @Test
    void shouldReturnTrainingWithCorrectTrainer() {
        Timetable timetable = new Timetable();
        Group groupAdult = new Group("Карате", Age.ADULT, 90);
        Group groupChild = new Group("Карате", Age.CHILD, 90);
        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        TrainingSession trainingSessionForAdult = new TrainingSession(groupAdult, coachIvanov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionForChild = new TrainingSession(groupChild, coachPetrov, DayOfWeek.THURSDAY
                , new TimeOfDay(14, 0));
        timetable.addNewTrainingSession(trainingSessionForAdult);
        timetable.addNewTrainingSession(trainingSessionForChild);
        assertEquals(coachIvanov, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).get(0).getCoach());
    }

    @Test
    void shouldReturnTrainingWithCorrectGroup() {
        Timetable timetable = new Timetable();
        Group groupAdult = new Group("Карате", Age.ADULT, 90);
        Group groupChild = new Group("Карате", Age.CHILD, 60);
        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        TrainingSession trainingSessionForAdult = new TrainingSession(groupAdult, coachIvanov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionForChild = new TrainingSession(groupChild, coachPetrov, DayOfWeek.FRIDAY
                , new TimeOfDay(13, 0));
        timetable.addNewTrainingSession(trainingSessionForChild);
        timetable.addNewTrainingSession(trainingSessionForAdult);
        assertEquals(groupAdult, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).get(0).getGroup());
    }

    @Test
    void shouldReturnCorrectTrainerForGivenTrainingTime() {
        Timetable timetable = new Timetable();
        Group groupAdult = new Group("Карате", Age.ADULT, 90);
        Group groupChild = new Group("Карате", Age.ADULT, 90);
        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        TrainingSession trainingSessionForAdult = new TrainingSession(groupAdult, coachIvanov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionForChild = new TrainingSession(groupChild, coachPetrov, DayOfWeek.MONDAY
                , new TimeOfDay(14, 0));

        timetable.addNewTrainingSession(trainingSessionForAdult);
        timetable.addNewTrainingSession(trainingSessionForChild);
        assertEquals(coachPetrov, timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14
                , 0)).get(0).getCoach());

    }

    @Test
    void shouldPlaceTrainerWithMostTrainingsInTheWeekFirstInList() {
        Timetable timetable = new Timetable();
        Group firstGroupAdult = new Group("Карате", Age.ADULT, 90);
        Group secondGroupAdult = new Group("Танцы", Age.ADULT, 90);
        Group thirdGroupAdult = new Group("Фитнес", Age.ADULT, 90);

        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        Coach coachSidorov = new Coach("Сидоров", "Сидор", "Сидорович");

        TrainingSession trainingSessionIvanovMonday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionIvanovWednesday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.WEDNESDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionIvanovFriday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.FRIDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionForIvanovSunday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.SUNDAY
                , new TimeOfDay(13, 0));

        TrainingSession trainingSessionPetrovTuesday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.TUESDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionPetrovThursday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.THURSDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionPetrovSaturday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.SATURDAY
                , new TimeOfDay(13, 0));

        TrainingSession trainingSessionSidorovMonday = new TrainingSession(thirdGroupAdult, coachSidorov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionSidorovSaturday = new TrainingSession(thirdGroupAdult, coachSidorov, DayOfWeek.SATURDAY
                , new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(trainingSessionIvanovMonday);
        timetable.addNewTrainingSession(trainingSessionIvanovWednesday);
        timetable.addNewTrainingSession(trainingSessionIvanovFriday);
        timetable.addNewTrainingSession(trainingSessionForIvanovSunday);
        timetable.addNewTrainingSession(trainingSessionPetrovTuesday);
        timetable.addNewTrainingSession(trainingSessionPetrovThursday);
        timetable.addNewTrainingSession(trainingSessionPetrovSaturday);
        timetable.addNewTrainingSession(trainingSessionSidorovMonday);
        timetable.addNewTrainingSession(trainingSessionSidorovSaturday);
        assertEquals(coachIvanov, timetable.getCountByCoaches().get(0).getCoach());
    }


    @Test
    void shouldPlaceTrainerWithFewestTrainingsLastInList() {
        Timetable timetable = new Timetable();
        Group firstGroupAdult = new Group("Карате", Age.ADULT, 90);
        Group secondGroupAdult = new Group("Танцы", Age.ADULT, 90);
        Group thirdGroupAdult = new Group("Фитнес", Age.ADULT, 90);

        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        Coach coachSidorov = new Coach("Сидоров", "Сидор", "Сидорович");

        TrainingSession trainingSessionIvanovMonday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionIvanovWednesday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.WEDNESDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionIvanovFriday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.FRIDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionForIvanovSunday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.SUNDAY
                , new TimeOfDay(13, 0));

        TrainingSession trainingSessionPetrovTuesday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.TUESDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionPetrovThursday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.THURSDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionPetrovSaturday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.SATURDAY
                , new TimeOfDay(13, 0));

        TrainingSession trainingSessionSidorovMonday = new TrainingSession(thirdGroupAdult, coachSidorov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionSidorovSaturday = new TrainingSession(thirdGroupAdult, coachSidorov, DayOfWeek.SATURDAY
                , new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(trainingSessionIvanovMonday);
        timetable.addNewTrainingSession(trainingSessionIvanovWednesday);
        timetable.addNewTrainingSession(trainingSessionIvanovFriday);
        timetable.addNewTrainingSession(trainingSessionForIvanovSunday);
        timetable.addNewTrainingSession(trainingSessionPetrovTuesday);
        timetable.addNewTrainingSession(trainingSessionPetrovThursday);
        timetable.addNewTrainingSession(trainingSessionPetrovSaturday);
        timetable.addNewTrainingSession(trainingSessionSidorovMonday);
        timetable.addNewTrainingSession(trainingSessionSidorovSaturday);
        assertEquals(coachSidorov, timetable.getCountByCoaches().get(2).getCoach());
    }

    @Test
    void shouldPlaceTrainerWithMediumTrainingCountInMiddleOfList() {
        Timetable timetable = new Timetable();
        Group firstGroupAdult = new Group("Карате", Age.ADULT, 90);
        Group secondGroupAdult = new Group("Танцы", Age.ADULT, 90);
        Group thirdGroupAdult = new Group("Фитнес", Age.ADULT, 90);

        Coach coachIvanov = new Coach("Иванов", "Иван", "Иванович");
        Coach coachPetrov = new Coach("Петров", "Петр", "Петрович");
        Coach coachSidorov = new Coach("Сидоров", "Сидор", "Сидорович");

        TrainingSession trainingSessionIvanovMonday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionIvanovWednesday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.WEDNESDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionIvanovFriday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.FRIDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionForIvanovSunday = new TrainingSession(firstGroupAdult, coachIvanov, DayOfWeek.SUNDAY
                , new TimeOfDay(13, 0));

        TrainingSession trainingSessionPetrovTuesday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.TUESDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionPetrovThursday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.THURSDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionPetrovSaturday = new TrainingSession(secondGroupAdult, coachPetrov, DayOfWeek.SATURDAY
                , new TimeOfDay(13, 0));

        TrainingSession trainingSessionSidorovMonday = new TrainingSession(thirdGroupAdult, coachSidorov, DayOfWeek.MONDAY
                , new TimeOfDay(13, 0));
        TrainingSession trainingSessionSidorovSaturday = new TrainingSession(thirdGroupAdult, coachSidorov, DayOfWeek.SATURDAY
                , new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(trainingSessionIvanovMonday);
        timetable.addNewTrainingSession(trainingSessionIvanovWednesday);
        timetable.addNewTrainingSession(trainingSessionIvanovFriday);
        timetable.addNewTrainingSession(trainingSessionForIvanovSunday);
        timetable.addNewTrainingSession(trainingSessionPetrovTuesday);
        timetable.addNewTrainingSession(trainingSessionPetrovThursday);
        timetable.addNewTrainingSession(trainingSessionPetrovSaturday);
        timetable.addNewTrainingSession(trainingSessionSidorovMonday);
        timetable.addNewTrainingSession(trainingSessionSidorovSaturday);
        assertEquals(coachPetrov, timetable.getCountByCoaches().get(1).getCoach());
    }
}
