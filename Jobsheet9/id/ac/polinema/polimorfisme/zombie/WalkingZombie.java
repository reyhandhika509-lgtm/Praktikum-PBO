package id.ac.polinema.polimorfisme.zombie;

public class WalkingZombie extends Zombie {
    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int bonus = switch (level) {
            case 1 -> health * 10 / 100;
            case 2 -> health * 30 / 100;
            case 3 -> health * 40 / 100;
            default -> 0;
        };
        health = Math.min(100, health + bonus);
    }

    @Override
    public void destroyed() {
        health -= health * 20 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Walking Zombie Data = \n" + super.getZombieInfo();
    }
}