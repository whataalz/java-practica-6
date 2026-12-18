package org.example;

public class Dog implements RunAction, Swimmable, Participant {
    private String name;
    private int energy;
    private int runSpeed;
    private int swimSpeed;

    public Dog(String name, int energy, int runSpeed, int swimSpeed) {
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
        return "Собака";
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
        int required = (distance / 100) * 15;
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
