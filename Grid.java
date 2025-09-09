public class Grid implements BattleConstants
{
    // Copy over your Grid class into here
    public static final int NUM_ROWS = 10;
    public static final int NUM_COLS = 10;
    private Location[][] grid;
    
    public Grid()
    {
        grid = new Location[NUM_ROWS][NUM_COLS];
        for(int r = 0; r < NUM_ROWS; r++)
        {
            for(int c = 0; c < NUM_COLS; c++)
            {
                grid[r][c] = new Location();
            }
        }
    }
    
    public void markHit(int row, int col)
    {
        grid[row][col].markHit();
    }
    
    public void markMiss(int row, int col)
    {
        grid[row][col].markMiss();
    }
    
    public void setStatus(int row, int col, int status)
    {
        grid[row][col].setStatus(status); 
    }
    
    public int getStatus(int row, int col)
    {
        return grid[row][col].getStatus();
    }
    
    public boolean alreadyGuessed(int row, int col)
    {
        return !grid[row][col].isUnguessed();
    }
    
    public void setShip(int row, int col, boolean val)
    {
        grid[row][col].setShip(val);
    }
    
    public boolean hasShip(int row, int col)
    {
        return grid[row][col].hasShip();
    }
    
    public Location get(int row, int col)
    {
        return grid[row][col];
    }
    
    public int numRows()
    {
        return NUM_ROWS;
    }
    
    public int numCols()
    {
        return NUM_COLS;
    }
    
    public void printStatus()
    {
       
        for(int c = 1; c <= NUM_COLS; c++)
        {
            System.out.print(" " + c);
        }
        System.out.println();
        for(int r = 0; r < NUM_ROWS; r++)
        {
            System.out.print((char) (65 + r) + " ");
            for(int c = 0; c < NUM_COLS; c++)
            {
                if(grid[r][c].checkHit())
                    System.out.print("X ");
                else if(grid[r][c].checkMiss())
                    System.out.print("O ");
                else
                    System.out.print("- ");
            }
            System.out.println();
        }
    }
  
    public void printShips()
    {
        for(int c = 1; c <= NUM_COLS; c++)
        {
            System.out.print(" " + c);
        }
        System.out.println();
        for(int r = 0; r < NUM_ROWS; r++)
        {
            System.out.print((char) (65 + r) + " ");
            for(int c = 0; c < NUM_COLS; c++)
            {
                if(grid[r][c].hasShip())
                    System.out.print("X ");
                else
                    System.out.print("- ");
            }
            System.out.println();
        }
    }
  
    public boolean addShip(Ship s)
    {
        int length = s.getLength();
        int row = s.getRow();
        int col = s.getCol();
        int direction = s.getDirection();
        int rChange = 0;
        int cChange = 0;
        if(direction == HORIZONTAL)
            cChange = 1;
        else
            rChange = 1;
        for(int i = 0; i < length; i++)
        {
            if(grid[row][col].hasShip())
            {
                System.out.println("That will overlap another ship. Try again.");
                return false;
            }
            row += rChange;
            col += cChange;
        }
        for(int i = 0; i < length; i++)
        {
            grid[row][col].setShip(true);
            row -= rChange;
            col -= cChange;
        }
        return true;
    }
}