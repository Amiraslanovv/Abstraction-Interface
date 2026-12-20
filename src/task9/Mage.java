package task9;

public class Mage extends GameCharacter implements Healable {


    public Mage(String name, int health, int damage) {
        super(name, health, damage);
    }

    @Override
    void attack() {
        if (health == 0) {
            System.out.println(name + " already dead.");
            return;
        }
        System.out.println(name+" attacks with spell. Damage: "+damage);
    }


    @Override
    void takeDamage(int damage) {
        if (health == 0) {
            System.out.println(name + " already dead.");
            return;
        }
        if (damage <= 0) {
            System.out.println("Damage must be greater than 0.");
            return;
        }
        health -= damage;
        if (health <= 0) {
            health = 0;
            System.out.println(name + " died.");
        } else {
            System.out.println(name+" took "+damage+" damage. Health: "+health);
        }
    }

    @Override
    public void heal(int amount) {
        if (health == 0) {
            System.out.println(name + " is dead and cannot be healed.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Heal amount must be greater than 0.");
            return;
        }
        health = Math.min(health + amount, 100);
        System.out.println(name + " healed. Health: " + health);
    }
}
