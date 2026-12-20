package task9;

public class Main {
    static void main(String[] args) {
        GameCharacter[] characters={
                new Warrior("Warrior",90,30),
                new Mage("Mage",100,20),
                new Archer("Archer",85,25)
        };
        for(int round=1; round<=4; round++){
            System.out.println("Round "+round);
            for(int i=0;i<characters.length;i++){
                GameCharacter attacker=characters[i];
                GameCharacter defender=characters[(i+1)%characters.length];
                if(attacker.health>0 && defender.health>0){
                    attacker.attack();
                    defender.takeDamage(attacker.damage);
                }
            }
            System.out.println("-------------------");
            characters[1].attack();
            ((Healable) characters[0]).heal(20);
        }
    }
}
