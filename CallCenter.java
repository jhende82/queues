/**
 * Project 3 CallCenter class, it implements (for a simulation)
 * a call center, keeping track of incoming calls and answering
 * calls at the front of the queue when it their time.
 * 
 * @author MAPQ
 * @author jhende82@charlotte.edu
 * @version Mar 09, 2025
 */
public class CallCenter
{
    /**
     * Instance variables for this class.
     * Define an array for the call queue,
     * and instance variable for the call
     * that is on the line, and counters
     * for the clock (time) and for the
     * number of elements in the queue.
     */
    private Call[] queue;
    private int queueSize;
    private Call callOnLine;
    private int clock;

    /**
     * Default constructor for the CallCenter, initializes
     * all instance variables with default values.
     */
    public CallCenter()
    {
        this.queue = new Call[10];
        this.queueSize = 0;
        this.callOnLine = null;
        this.clock = 0;
    }

    /**
     * Adds a call to the call queue.
     * 
     * @param n name of the caller.
     * @param v vip status of the caller.
     * @param d during of this call.
     * @return true if the call is added to the call queue, 
     * false otherwise.
     * @throws IllegalArgumentException if name or duration are invalid
     */
    public boolean addCall(String n, boolean v, int d)
    {
        if (n == null || n.trim().isEmpty() ||d <= 0) {
            throw new IllegalArgumentException("Invalid name or duration");
        }
        if(queueSize >= 10){
            return false;
        }
        Call temp = new Call(n,v,d);

        if(v){
            for(int i = queueSize; i>0; i--){
                queue[i] = queue[i-1];
            }
            queue[0] = temp;
        }else{
            queue[queueSize] = temp;
        }
        queueSize++;
        return true;

    }

    /**
     * Simulates answering the call from the call
     * in the front of the queue.
     * @return null if an error is found, or the call 
     * object if answered.
     */
    public Call answerCall()
    {
        if(isBusy() || queueSize == 0){
            return null;
        }
        callOnLine = queue[0];
        for(int i = 1; i < queueSize; i++){
            queue[i-1] = queue[i];
        }
        queue[queueSize--] = null;
        return callOnLine;
    }

    /**
     * The call center has a max capacity, at which point it
     * cannot take new calls until it answers and hangs up on
     * another call. This returns true if we are at capacity.
     * @return true if call center is full
     */
    public boolean isCallCenterAtCapacity()
    {
        if(queueSize == 10){
            return true;
        }
        return false;
    }

    /**
     * Returns the number of calls waiting to be answered.
     * @return number of calls in queue
     */
    public int numCallsWaiting()
    {
        return queueSize;
    }

    /**
     * Given a caller name, this returns the position in 
     * the queue for a caller. If there is no call with 
     * that name, then it returns -1. Worth noting that 
     * the call at the front of the queue is at position
     * 1 (but internally it is at index 0)
     * @param n name of the caller to search for
     * @return position (1..n) or -1 if not found
     */
    public int positionInLine(String n)
    {
        for(int i = 0; i < queueSize; i++){
            if(queue[i].getName().equals(n)){
                return i + 1;
            }
        }
        return -1;
    }

    /**
     * Is the call center busy, i.e., are they on a call
     * right now?
     * @return true if call center is on a call
     */
    public boolean isBusy()
    {
        if(callOnLine != null){
            return true;
        }
        return false;
    }

    /**
     * Returns the call object that is current on the call 
     * with the call center. If there is no current call, 
     * returns null.
     * @return call object for the current call.
     */
    public Call onTheLine()
    {
        return callOnLine;
    }

    /**
     * Simulates time passing. The clock ticks and decrements
     * the time left on the call for a call that is online.
     */
    public void clockTick()
    {
        clock++;
        if(callOnLine != null){
            callOnLine.decrement();
            if(callOnLine.getDuration() == 0){
                callOnLine = null;
            }
        }
    }

    /**
     * Returns the current time in the simulation.
     * @return value of the clock
     */
    public int getClock()
    {
        return clock;
    }
}
