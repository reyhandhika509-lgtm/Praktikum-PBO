package id.ac.polinema.polimorfisme.zombie;

public class JumpingZombie extends Zombie {
    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        int bonus = switch (level) {
            case 1 -> health * 30 / 100;
            case 2 -> health * 40 / 100;
            case 3 -> health * 50 / 100;
            default -> 0;
        };
        health = Math.min(100, health + bonus);
    }

    @Override
    public void destroyed() {
        health -= health * 10 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Jumping Zombie Data = \n" + super.getZombieInfo();
    }
}