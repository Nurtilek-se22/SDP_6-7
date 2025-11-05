package patterns.strategy;

public class MeleeAttack implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("⚔️ Мощная атака мечом в ближнем бою!");
    }
}