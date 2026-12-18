package org.example;

public class Duck implements RunAction, Swimmable, Flyable, Participant {
    private String name;
    private int energy;
    private int runSpeed;
    private int swimSpeed;
    private int flySpeed;

    public Duck(String name, int energy, int runSpeed, int swimSpeed, int flySpeed) {
        this.name = name;
        this.energy = Math.max(0, Math.min(100, energy));
        this.runSpeed = runSpeed;
        this.swimSpeed = swimSpeed;
        this.flySpeed = flySpeed;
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
        return "Утка";
    }

    @Override
    public int getRunSpeed() {
        return runSpeed;
    }

    @Override
    public int getSwimSpeed() {
        return swimSpeed;
    }

    @Override
    public int getFlySpeed() {
        return flySpeed;
    }

    private void spendEnergy(int distance) {
        int required = (distance / 100) * 8;
        if (energy < required) {
            throw new IllegalStateException("Участник " + name + " не может выполнить действие: требуется " + required + " энергии, доступно " + energy + ".");
        }
        energy -= required;
    }

    @Override
    public void run(int distance) {
        spendEnergy(distance);
        System.out.println(name + " пробежала " + distance + " м со скоростью " + runSpeed + " м/с");
    }

    @Override
    public void swim(int distance) {
        spendEnergy(distance);
        System.out.println(name + " проплыла " + distance + " м со скоростью " + swimSpeed + " м/с");
    }

    @Override
    public void fly(int distance) {
        spendEnergy(distance);
        System.out.println(name + " пролетела " + distance + " м со скоростью " + flySpeed + " м/с");
    }
}
