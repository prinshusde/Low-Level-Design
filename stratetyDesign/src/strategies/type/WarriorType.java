package strategies.type;

public class WarriorType implements CharacterTypeStrategy{
    public String getTypeName() {
        return "Warrior";
    }

    public void specialMove() {
        System.out.println("Uses a powerful battle roar!");
    }
}
