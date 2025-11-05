package patterns.strategy;

public class RangedAttack implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("🏹 Стрела пущена издалека!");
    }
}