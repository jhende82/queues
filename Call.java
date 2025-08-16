/**
 * Project 3 - Call class, used to model a caller
 * into a call center. It stores name of the caller,
 * VIP status and duration of the call.
 * 
 * @author  jhende82@charlotte.edu
 * @version July 07, 2025
 */
public class Call 
{
    /**
     * declare instance variables for name, vip, 
     * and duration.
     */
    private String name;
    private boolean vip;
    private int duration;

    /**
     * Constructor that initializes all variables 
     * with default values.
     */
    public Call()
    {
        this.name = "Unknown Caller";
        this.vip = false;
        this.duration = 10;
    }

    /**
     * Constructor that initializes all instance variables
     * with values passed as parameters.
     * @param name name of the caller
     * @param vip boolean true if caller is VIP, false otherwise
     * @param duration length of the call in fake units
     */
    public Call(String name, boolean vip, int duration)
    {
        this.name = name;
        this.vip = vip;
        this.duration = duration;
    }

    /**
     * Gets the name of the person calling.
     * @return name of the caller
     */
    public String getName()
    {
        return name;
    }

    /**
     * Returns if caller is a vip or not.
     * @return true if caller is vip, false if not
     */
    public boolean isVIP()
    {
        return vip;
    }

    /**
     * Gets the duration of how long the call has lasted.
     * @return duration of call
     */
    public int getDuration()
    {
        return duration;
    }

    /**
     * Decreases the duration so call can reach completion.
     */
    public void decrement()
    {
        if(duration > 0){
            duration = duration - 1;
        }
    }
}
