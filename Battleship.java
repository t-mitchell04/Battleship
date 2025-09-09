import java.util.*;
public class Battleship implements BattleConstants {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        Player p1 = new Player(true, "Player 1");
        Player p2 = new Player(true, "Player 2");
        
        p1.placeShips();
        p1.printMyShips();
        
        p2.placeShips();
        p2.printMyShips();
        
        do
        {
            p2.attack(p1);
            if(p1.checkWinningStatus(p2))
                break;
            p1.attack(p2);
            if(p2.checkWinningStatus(p1))
                break;
        }
        while(true);
        
        p1.printMyShips();
        p2.printMyGuesses();
        p2.printMyShips();
        p1.printMyGuesses();
        
        input.close();
    }
}