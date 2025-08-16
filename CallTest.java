import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*; 

import itsc2214.*;
/**
 * Test the call class.
 * Runs many test cases to cover all the methods created
 * in the call class to make sure proper funciton 
 * is achieved
 * 
 * @author  jhende82@charlotte.edu
 * @version Jul 11, 2025
 */
public class CallTest {
    private Call call1;
    private Call input;

    /**
     * Initializes the two different types of constructors.
     */
    @Before
    public void setup(){
        call1 = new Call();
        input = new Call("Cody", true, 10);
    }
    
    /**
     * Test the default constructor.
     */
    @Test
    public void testDefaultConstructor(){
        assertEquals("Unknown Caller", call1.getName());
        assertEquals(10, call1.getDuration());
        assertFalse(call1.isVIP());
    }

    /**
     * Test the constructor with inputs.
     */
    @Test
    public void testInputConstructor(){
        assertEquals("Cody", input.getName());
        assertEquals(10, input.getDuration());
        assertTrue(input.isVIP());
    }

    /**
     * Test the decrement method to make sure it decreases
     * the duration by 1.
     */
    @Test
    public void testDecrement(){
        input.decrement();
        assertEquals(9, input.getDuration());
    }

}
