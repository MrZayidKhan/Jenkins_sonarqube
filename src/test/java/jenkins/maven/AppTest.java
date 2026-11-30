package jenkins.maven;

import junit.framework.TestCase;

public class AppTest extends TestCase 
{
    private App app;

    @Override
    protected void setUp() throws Exception 
    {
        super.setUp();
        app = new App();
    }

    public void testAdd() 
    {
        assertEquals(5, app.add(2, 3));
        assertEquals(-2, app.add(3, -5));
    }

    public void testSubtract() 
    {
        assertEquals(3, app.subtract(5, 2));
        assertEquals(8, app.subtract(3, -5));
    }

    public void testMultiply() 
    {
        assertEquals(12, app.multiply(4, 3));
        assertEquals(0, app.multiply(4, 0));
    }

    public void testDivide() 
    {
        assertEquals(5, app.divide(10, 2));
    }

    public void testDivideByZero() 
    {
        try 
        {
            app.divide(10, 0);
            fail("Expected IllegalArgumentException");
        } 
        catch (IllegalArgumentException expected) 
        {
            assertEquals("Cannot divide by zero", expected.getMessage());
        }
    }
}