public class Main {
    public static void main(String[] args) {
        OldStriker modernStriker = new OldStriker("Cristiano Ronaldo");

        Player player = new StrikerAdapter(modernStriker);

        player.attack();
        player.defend();
        player.passBall();
        player.pressure();
    }
}