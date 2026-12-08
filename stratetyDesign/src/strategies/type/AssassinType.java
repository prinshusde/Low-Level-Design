package strategies.type;

public class AssassinType implements CharacterTypeStrategy{
    public String getTypeName() {
        return "Assassin";
    }

    public void specialMove() {
        System.out.println("Performs a stealth strike!");
    }
}
