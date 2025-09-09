public class Location implements BattleConstants
{
    private boolean shipPresent;
    private int status;
    //Implement the Location class here
    public Location()
    {
        shipPresent = false;
        status = UNGUESSED;
    }
    public boolean checkHit()
    {
        if(status == HIT)
            return true;
        return false;
    }
    public boolean checkMiss()
    {
        if(status == MISSED)
            return true;
        return false;
    }
    public boolean isUnguessed()
    {
        if(status == UNGUESSED)
            return true;
        return false;
    }
    public void markHit()
    {
        status = HIT;
    }
    public void markMiss()
    {
        status = MISSED;
    }
    public boolean hasShip()
    {
        return shipPresent;
    }
    public void setShip(boolean val)
    {
        shipPresent = val;
    }
    public void setStatus(int status)
    {
        this.status = status;
    }
    public int getStatus()
    {
        return status;
    }
    @Override
    public String toString()
    {
        String rString = "This location ";
        if(hasShip())
            rString += "has a ship";
        else
            rString += "does not have a ship";
        
        if(checkHit())
            rString += " and has been hit ";
        else if(checkMiss())
            rString += " and has been missed ";
        else
            rString += " and has not been attacked";
        return rString;
    }
}