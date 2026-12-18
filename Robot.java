package org.example;

import java.util.Random;

public class Robot implements RunAction, Swimmable, Participant {
    private String name;
    private int energy;
    private int runSpeed;
    private int swimSpeed;
    private Random random = new Random();

    public Robot(String name, int energy, int runSpeed, int swimSpeed) {
        this.name = name;
        this.energy = Math.max(0, Math.min(100, energy));
        this.runSpeed = runSpeed;
        this.swimSpeed = swimSpeed;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getEnergy() {
        return energy;
    }

    @Override
    public void restoreEnergy() {
        this.energy = 100;
    }

    @Override
    public String getType() {
        return "Робот";
    }

    @Override
    public int getRunSpeed() {
        return runSpeed;
    }

    @Override
    public int getSwimSpeed() {
        return swimSpeed;
    }

    private void spendEnergy(int distance) {
        if (random.nextInt(100) < 10) {
            throw new RuntimeException("У участника " + name + " произошёл отказ механизма!");
        }
        int required = (distance / 100) * 10;
        if (energy < required) {
            throw new IllegalStateException("Участник " + name + " не может выполнить действие: требуется " + required + " энергии, доступно " + energy + ".");
        }
        energy -= required;
    }

    @Override
    public void run(int distance) {
        spendEnergy(distance);
        System.out.println(name + " пробежал " + distance + " м со скоростью " + runSpeed + " м/с");
    }

    @Override
    public void swim(int distance) {
        spendEnergy(distance);
        System.out.println(name + " проплыл " + distance + " м со скоростью " + swimSpeed + " м/с");
    }
}
