package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import static ua.com.foxminded.integerdivision.IntegerUtility.*;

class IntegerUtilityTest {

    @Test
    void lengthOf_singleNumber_one() {
        assertEquals(1, countLengthOf(1));
    }

    @Test
    void lengthOf_threeNumbers_three() {
        assertEquals(3, countLengthOf(123));
    }
    
    @Test 
    void concatenate_oneEighteen_oneHunderedEighteen() {
        assertEquals(118, concatenate(1, 18));
    }
    
    @Test 
    void concatenate_elevenEight_oneHunderedEighteen() {
        assertEquals(118, concatenate(11, 8));
    }
    
    @Test 
    void splitToDigits_someNumbers_arrayOfNumbers() {
        assertArrayEquals(new int[] {1,2,3,4}, splitToDigits(1234));
    }
    
    @Test 
    void splitToDigits_number_arrayOfOneNumber() {
        assertArrayEquals(new int[] {1}, splitToDigits(1));
    }
    
}
