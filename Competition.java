package org.example;

import java.util.ArrayList;
import java.util.List;

public class Competition {
    private List<Participant> participants = new ArrayList<>();
    private static int totalCompetitions = 0;

    public void addParticipant(Participant p) {
        participants.add(p);
    }

    public static int getTotalCompetitions() {
        return totalCompetitions;
    }

    public void runCompetition() {
        System.out.println("=== НАЧАЛО СОРЕВНОВАНИЯ ===");
        List<Participant> survivors = new ArrayList<>();
        List<Participant> disqualified = new ArrayList<>();

        for (Participant p : participants) {
            System.out.println("\nУчастник: " + p.getName() + " (" + p.getType() + ")");
            boolean isDisqualified = false;

            String[] stages = {"бег", "плавание", "полёт"};
            for (String stage : stages) {
                if (isDisqualified) break;

                try {
                    if (stage.equals("бег")) {
                        if (p instanceof RunAction r) r.run(100);
                        else System.out.println("Участник " + p.getName() + " не умеет выполнять действие: бег.");
                    } else if (stage.equals("плавание")) {
                        if (p instanceof Swimmable s) s.swim(100);
                        else System.out.println("Участник " + p.getName() + " не умеет выполнять действие: плавание.");
                    } else if (stage.equals("полёт")) {
                        if (p instanceof Flyable f) f.fly(100);
                        else System.out.println("Участник " + p.getName() + " не умеет выполнять действие: полёт.");
                    }
                    System.out.println("Состояние: " + p.getName() + ", энергия = " + p.getEnergy());

                } catch (IllegalStateException e) {
                    System.out.println(e.getMessage());
                    isDisqualified = true;
                } catch (UnsupportedOperationException e) {
                    System.out.println(e.getMessage());
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                    isDisqualified = true;
                }
            }

            if (isDisqualified) {
                disqualified.add(p);
            } else {
                survivors.add(p);
            }
        }

        System.out.println("\n=== ИТОГИ ===");
        System.out.println("Выжившие:");
        Participant winner = null;
        for (Participant p : survivors) {
            System.out.println("- " + p.getName() + " (энергия: " + p.getEnergy() + ")");
            if (winner == null || p.getEnergy() > winner.getEnergy()) {
                winner = p;
            }
        }

        System.out.println("Дисквалифицированные:");
        for (Participant p : disqualified) {
            System.out.println("- " + p.getName());
        }

        if (winner != null) {
            System.out.println("Победитель: " + winner.getName() + " (" + winner.getType() + ") с энергией " + winner.getEnergy());
        } else {
            System.out.println("Победителей нет.");
        }

        totalCompetitions++;
    }
}
