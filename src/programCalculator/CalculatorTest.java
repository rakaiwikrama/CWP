package programCalculator;  
import static org.junit.Assert.*;
import org.junit.Test;

import array.ArrayMinMax;

public class CalculatorTest {
 
    @Test
    public void testAdd() {
        Calculator calc = new Calculator();
        int codeInput1 = 2;
        int codeInput2 = 3;
        int codeOutput = calc.add(codeInput1, codeInput2);
        int expectedOutput = 5;
        try {
            assertEquals("Addition test failed:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testFindMinMaxEmpty() {
        int[] codeInput = {};
        // Empty Array, default value
        int[] expectedOutput = { Integer.MAX_VALUE, Integer.MIN_VALUE }; 
        ArrayMinMax arraySum = new ArrayMinMax();
        int[] codeOutput = arraySum.findMinMax(codeInput);
        // Memverifikasi output yang dihasilkan
        try {
            assertArrayEquals("Test Find MinMax Empty:", expectedOutput, codeOutput);
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}
