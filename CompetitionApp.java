package org.example;

public class CompetitionApp {
    public static void main(String[] args) {
        Robot robot = new Robot("R2-D2", 100, 15, 8);
        Dog dog = new Dog("Бобик", 80, 12, 6);
        Duck duck = new Duck("Дональд", 60, 5, 10, 20);

        Competition competition = new Competition();
        competition.addParticipant(robot);
        competition.addParticipant(dog);
        competition.addParticipant(duck);

        competition.runCompetition();

        System.out.println("\n=== типа демонстрация исключениЯ ===");
        try {
            throw new UnsupportedOperationException("Участник " + dog.getName() + " не умеет выполнять действие: полёт.");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nВсего проведено соревнований: " + Competition.getTotalCompetitions());
    }
}
