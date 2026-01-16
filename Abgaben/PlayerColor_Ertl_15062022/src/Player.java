package PlayerColors;


public class Player {
    private String name;
    private Color color;
    private int playerID;
    public static int playerCount;
    public static Color[] assingedColors;

    public Player(String name, Color color) {
        this.name = name;
        this.color = color;
        assingedColors[assingedColors.length+1] = color;
    }

    public int compareTo(Player player1, Player player2) {
        if (player1.getColor() == player2.getColor()) {

        }
        return 0;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public int getPlayerID() {
        return playerID;
    }

    public static void main(String[] args) {

    }

    @Override
    public String toString() {
        return "";
    }
}
