public class Ship implements BattleConstants
{
    private int row;
    private int col;
    private int length;
    private int direction;
 
    public Ship(int length)
    {
        row = UNSET;
        col = UNSET;
        this.length = length;
        direction = UNSET;
    }
    
    public Ship(int row, int col, int direction, int length)
    {
        this.row = row;
        this.col = col;
        this.direction = direction;
        this.length = length;
    }
   
    public boolean isLocationSet()
    {
        return row != UNSET && col != UNSET;
    }
    
    public boolean isDirectionSet()
    {
        return direction != UNSET;
    }
   
    public void setLocation(int row, int col)
    {
        this.row = row;
        this.col = col;
    }
    
    public void setDirection(int direction)
    {
        this.direction = direction;
    }
   
    public int getRow()
    {
        return row;
    }
   
    public int getCol()
    {
        return col;
    }
  
    public int getLength()
    {
        return length;
    }
 
    public int getDirection()
    {
        return direction;
    }
  
    private String directionToString()
    {
        if(!isLocationSet())
            return "unset direction";
        if(getDirection() == HORIZONTAL)
            return "horizontal";
        else
            return "vertical";
    }
   
    private String locationToString()
    {
        if(isLocationSet())
            return "(" + getRow() + ", " + getCol() + ")";
        return "(unset location)";
    }
   
    public String toString()
    {
        return directionToString() + " ship of length " + 
               getLength() + " at " + locationToString();
    }
}