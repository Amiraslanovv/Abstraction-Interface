package task9;

public abstract class GameCharacter {
    String name;
    int health;
    int damage;

    public GameCharacter(String name, int health, int damage) {
        this.name = name;
        if (health < 0) {
            this.health = 0;
        } else if (health > 100) {
            this.health = 100;
        } else {
            this.health = health;
        }
        if (damage < 0) {
            this.damage = 0;
        } else if (damage > 100) {
            this.damage = 100;
        } else {
            this.damage = damage;
        }
    }

    abstract void attack();

    abstract void takeDamage(int damage);

}
