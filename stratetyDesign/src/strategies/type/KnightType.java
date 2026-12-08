package strategies.type;

public class KnightType implements CharacterTypeStrategy{
    public String getTypeName() {
        return "Knight";
    }
    public void specialMove() {
        System.out.println("Performs a shield bash!");
    }
}
