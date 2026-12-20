package task9;

public class Archer extends GameCharacter {

    public Archer(String name, int health, int damage) {
        super(name, health, damage);
    }

    @Override
    void attack() {
        if(health == 0){
            System.out.println(name+" already dead.");
            return;
        }
        System.out.println(name+" attacks with arrow. Damage: "+damage);
    }


    @Override
    void takeDamage(int damage) {
        if(health == 0){
            System.out.println(name+" already dead.");
            return;
        }
        if(damage <= 0){
            System.out.println("Damage must be greater than 0.");
            return;
        }
        health -= damage;
        if(health <= 0){
            health = 0;
            System.out.println(name+" died.");
        }else {
            System.out.println(name+" took "+damage+" damage. Health: "+health);
        }
    }
}
