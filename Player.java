import java.util.*;
public class Player implements BattleConstants
{
    Scanner input = new Scanner(System.in);
    private int numShips;
    private Grid player;
    private Grid enemy;
    private boolean computer;
    private int requiredHits;
    private String name;
   
    public Player(boolean computer, String name)
    {
        numShips = 0;
        player = new Grid();
        enemy = new Grid();
        requiredHits = 0;
        for(int len: SHIP_LENGTHS)
        {
            requiredHits += len;
        }
        this.computer = computer;
        this.name = name;
    }
    
    public int getRequiredHits()
    {
        return requiredHits;
    }
    
    public String getName()
    {
        return name;
    }
    
   // Print your ships on the grid
    public void printMyShips()
    {
        player.printShips();
        System.out.println();
    }
    
    // Print opponent guesses
    public void printOpponentGuesses()
    {
        player.printStatus();
        System.out.println();
    }
    
    // Print your guesses
    public void printMyGuesses()
    {
        enemy.printStatus();
        System.out.println();
    }
    
    // Record a guess from the opponent
    public boolean recordOpponentGuess(int row, int col)
    {
        if(player.hasShip(row, col))
        {
            player.markHit(row, col);
            return true;
        } else {
            player.markMiss(row, col);
            return false;
        }
    }
    
    public void placeShips()
    {
        if(computer)
            computerPlaceShips();
        else
        {
            for(int len : SHIP_LENGTHS)
            {
                Ship s = new Ship(len);
                do
                {
                    s.setDirection(goodDirection());
                    s.setLocation(goodRow(s), goodCol(s));
                }
                while(!player.addShip(s));
            }
        }
        printMyShips();
    }
   
    private void computerPlaceShips()
    {
        for(int len : SHIP_LENGTHS)
        {
            Ship s = new Ship(len);
            do
            {
                s.setDirection(goodDirection());
                s.setLocation(goodRow(s), goodCol(s));
            }
            while(!player.addShip(s));
        }
    }
   
    private int goodDirection()
    {
        if(computer)
        {
            if(Math.random() < 0.5)
                return HORIZONTAL;
            return VERTICAL;
        }
        char d = 'U';
        while(d != 'H' || d != 'V')
        {
            System.out.println("Direction (H or V): ");
                d = Character.toUpperCase(input.nextLine().charAt(0));
            if(d == 'H')
                return HORIZONTAL;
            else if(d == 'V')
                return VERTICAL;
            else
                System.out.println("That is an invalid direction. Try Again.");
        }
        return 0;
    }
    private int goodRow(Ship s)
    {
        if(computer)
            return (int)(Math.random() * (Grid.NUM_ROWS - s.getLength()));
        int r;
        while(true)
        {
            System.out.print("Row (A-" + (char)(Grid.NUM_ROWS + 65) + "): ");
            r = (int) Character.toUpperCase(input.nextLine().charAt(0)) - 65;
            if(r < 0 || r > Grid.NUM_ROWS)
                System.out.println("That is off the map. Try again.");
            else if(s.getDirection() == VERTICAL && r > Grid.NUM_ROWS - s.getLength())
                System.out.println("Ship will extend off the map. Try again.");
            else
                return r;
        }
    }
    
    private int goodCol(Ship s)
    {
        if(computer)
            return (int)(Math.random() * (Grid.NUM_COLS - s.getLength()));
        int c;
        while(true)
        {
            System.out.println("Col (1-" + Grid.NUM_COLS + "): ");
            c = input.nextInt() - 1;
            input.nextLine();
            if(c < 0 || c > Grid.NUM_COLS)
                System.out.println("That is off the mpa. Try again.");
            else if(s.getDirection() == HORIZONTAL && c > Grid.NUM_COLS - s.getLength())
                System.out.println("Ship will extend off the map. Try again.");
            else
                return c;
        }
    }
    
    public void attack(Player opponent)
    {
        int row, col;
        Ship s = new Ship(0);
        boolean goodAttack = false;
//                  System.out.println("Here are your previous guesses.");
//                  printMyGuesses();
        do
        {
            row = goodRow(s);
            col = goodCol(s);
        }
        while(enemy.alreadyGuessed(row, col));
        
        if(opponent.recordOpponentGuess(row, col))
        {
            System.out.println("HIT!");
            enemy.markHit(row, col);
            requiredHits--;
        } else {
            System.out.println("Miss.");
            enemy.markMiss(row, col);
        }
        
    }
    
    public boolean checkWinningStatus(Player yours)
    {
        if(this.getRequiredHits() == 0)
        {
            System.out.println(yours.getName() + " is the winner!");
            return true;
        }
        return false;
    }
    
    private boolean offMap(Ship s)
    {
        if(s.getRow() < 0 || s.getCol() > 0)
        {
            System.out.println("Thats off the map. Try again.");
            return true;
        }
        int d = s.getDirection();
        int r = s.getRow();
        int c = s.getCol();
        int l = s.getLength();
        if(d == HORIZONTAL && c + l > Grid.NUM_COLS)
        {
            System.out.println("Ship extend off the map. Try again.");
            return true;
        }
        if(d == VERTICAL && r + l > Grid.NUM_ROWS)
        {
            System.out.println("Ship extend off the map. Try again.");
            return true;
        }
        if(r >= Grid.NUM_ROWS || c >= Grid.NUM_COLS)
        {
            System.out.println("That location is off the map. Try again.");
            return true;
        }
        return false;
    }
    
    public void chooseShipLocation(Ship s, int row, int col, int direction)
    {
        if(numShips < SHIP_LENGTHS.length)
        {
            s.setLocation(row, col);
            s.setDirection(direction);
            player.addShip(s);
            numShips++;
        }
    }
}