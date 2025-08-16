import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*; 

import itsc2214.*;
/**
 * Test the call center class methods.
 * A class to test the call center methods
 * to make sure that proper function is achieved
 * 
 * @author  jhende82@charlotte.edu
 * @version Jul 11, 2025
 */
public class CallCenterTest {
    
    private CallCenter center;

    /**
     * Creates a new call center for each test.
     */
    @Before
    public void setup(){
        center = new CallCenter();
    }

    /**
     * Test the default constructor.
     */
    @Test
    public void testDefaultConstructor(){
        assertEquals(0, center.getClock());
        assertEquals(0, center.numCallsWaiting());
        assertFalse(center.isBusy());
        assertFalse(center.isCallCenterAtCapacity());
        assertNull(center.onTheLine());
    }

    /**
     * Test teh add cal method and the position method.
     */
    @Test
    public void testAddCall(){
        center.addCall("Cody", true, 10);
        center.addCall("Charley", false, 10);
        assertEquals(2, center.numCallsWaiting());
        assertEquals(1, center.positionInLine("Cody"));
    }

    /**
     * Test the answer call method.
     */
    @Test
    public void testAnswerCall(){
        center.addCall("Cody", true, 10);
        Call temp = center.answerCall();
        assertEquals("Cody", temp.getName());
        assertTrue(center.isBusy());
        assertEquals(0, center.numCallsWaiting());
        assertNull(center.answerCall());
    }

    /**
     * Test teh clock tick method.
     */
    @Test
    public void testClockTick(){
        center.addCall("Cody", true, 1);
        center.answerCall();
        assertTrue(center.isBusy());
        center.clockTick();
        assertEquals(1, center.getClock());
        assertFalse(center.isBusy());
        assertNull(center.onTheLine());
    }

    /**
     * Test the queue is full. 
     */
    @Test
    public void testQueueFull() {
        for (int i = 0; i < 10; i++) {
            assertTrue(center.addCall("Caller" + i, false, 5));
        }
        assertFalse(center.addCall("Overflow", false, 5));
    }

    /**
     * Test adding a VIP to the queue.
     */
    @Test
    public void testAddingVIP(){
        for (int i = 0; i < 5; i++) {
            assertTrue(center.addCall("Caller" + i, false, 5));
        }
        center.addCall("Cody", true, 10);
        center.answerCall();
        assertEquals("Cody", center.onTheLine().getName());
    }

    /**
     * Test the call center at capacity method.
     */
    @Test
    public void testIsCallCenterAtCapacity(){
        assertFalse(center.isCallCenterAtCapacity());
        for (int i = 0; i < 10; i++) {
            assertTrue(center.addCall("Caller" + i, false, 5));
        }
        assertTrue(center.isCallCenterAtCapacity());
        
    }

    /**
     * Test the position method if name is not there.
     */
    @Test
    public void testPosition(){
        for (int i = 0; i < 10; i++) {
            assertTrue(center.addCall("Caller" + i, false, 5));
        }
        assertEquals(-1, center.positionInLine("Cody"));
    }

    /**
     * Test the answer call method again.
     */
    @Test
    public void testAnswerCall2(){
        for (int i = 0; i < 9; i++) {
            assertTrue(center.addCall("Caller" + i, false, 5));
        }
        center.answerCall();
        assertFalse(center.isCallCenterAtCapacity());
    }

    /**
     * Test the IllegalException with null name for add.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAddCallThrowsExceptionOnNullName() {
        center.addCall(null, false, 5);
    }

    /**
     * Test the illgeal argument exception for empty name.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAddCallThrowsExceptionOnEmptyName() {
        center.addCall("  ", true, 5);  // blank string
    }

    /**
     * Test the illgeal argument exception for zero duration.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAddCallThrowsExceptionOnZeroDuration() {
        center.addCall("Cody", false, 0);
    }

}
