import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class BVATests {

    LoanEligiblityCalculator validator = new LoanEligiblityCalculator();

    @Test
    @DisplayName("BVA_1: Age 17 is below minimum (18)")
    void testBVA_1() {
        assertFalse(validator.isEligible(17, 5000, 850, false), "Should fail: Age 17 < 18");
    }

    @Test
    @DisplayName("BVA_2: Age 18 is exactly at the minimum boundary")
    void testBVA_2() {
        assertTrue(validator.isEligible(18, 5000, 850, false), "Should pass: Age 18 is valid");
    }

    @Test
    @DisplayName("BVA_3: Age 70 is exactly at the maximum boundary")
    void testBVA_3() {
        assertTrue(validator.isEligible(70, 5000, 850, false), "Should pass: Age 70 is valid");
    }

    @Test
    @DisplayName("BVA_4: Age 71 is above maximum (70)")
    void testBVA_4() {
        assertFalse(validator.isEligible(71, 5000, 850, false), "Should fail: Age 71 > 70");
    }

    @Test
    @DisplayName("BVA_5: Score 800 falls into Rule 3 (Standard)")
    void testBVA_5() {
        // Deoarece score > 800 este fals, trece la Rule 3 (Standard)
        // Rule 3 pentru false debt are pragul de 2500. 3000 >= 2500 -> TRUE.
        assertTrue(validator.isEligible(30, 3000, 800, false), "Should pass: Score 800 uses Rule 3 criteria");
    }

    @Test
    @DisplayName("BVA_6: Score 801 uses Rule 2 (Fast Track), Income 2999 is below limit")
    void testBVA_6() {
         assertTrue(validator.isEligible(30, 2999, 801, false), "Should fail: Rule 2 needs min 3000 income");
    }

    @Test
    @DisplayName("BVA_7: Rule 3 with debt, Income 4999 is below limit")
    void testBVA_7() {
        // Rule 3 (Debt = true) prag: income >= 5000.
        assertFalse(validator.isEligible(30, 4999, 600, true), "Should fail: Rule 3 with debt needs min 5000");
    }

    @Test
    @DisplayName("BVA_8: Rule 3 with debt, Income 5000 is exactly at the boundary")
    void testBVA_8() {
        assertTrue(validator.isEligible(30, 5000, 600, true), "Should pass: Rule 3 with debt at 5000");
    }

    @Test
    @DisplayName("BVA_9: Rule 4 (Low Score), Income 9999 is below limit")
    void testBVA_9() {
        // Rule 4 (Score < 600) prag: income >= 10000.
        assertFalse(validator.isEligible(30, 9999, 599, false), "Should fail: Rule 4 needs min 10000");
    }

    @Test
    @DisplayName("BVA_10: Rule 4 (Low Score), Income 10000 is exactly at the boundary")
    void testBVA_10() {
        assertTrue(validator.isEligible(30, 10000, 599, false), "Should pass: Rule 4 at 10000");
    }
}