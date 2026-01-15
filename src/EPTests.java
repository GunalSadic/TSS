import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class EPTests {

    LoanEligiblityCalculator validator = new LoanEligiblityCalculator();

    // --- GRUP 1: Validarea Vârstei (Partiții Invalide) ---

    @Test
    @DisplayName("EP_01: Age < 18 (Partition: Invalid Low)")
    void testEP_AgeTooYoung() {
        assertFalse(validator.isEligible(10, 5000, 850, false));
    }

    @Test
    @DisplayName("EP_02: Age > 70 (Partition: Invalid High)")
    void testEP_AgeTooOld() {
        assertFalse(validator.isEligible(80, 5000, 850, false));
    }

    // --- GRUP 2: VIP (Score > 800) ---

    @Test
    @DisplayName("EP_03: VIP Partition (Score > 800, High Income)")
    void testEP_VIP_Valid() {
        // Debt is true to prove VIP ignores debt
        assertTrue(validator.isEligible(35, 4000, 850, true));
    }

    // --- GRUP 3: Standard (Score 600-800) ---

    @Test
    @DisplayName("EP_04: Standard Partition, No Debt, Valid Income")
    void testEP_Standard_NoDebt_Valid() {
        assertTrue(validator.isEligible(35, 2800, 700, false));
    }

    @Test
    @DisplayName("EP_05: Standard Partition, No Debt, Invalid Income")
    void testEP_Standard_NoDebt_Invalid() {
        assertFalse(validator.isEligible(35, 2000, 700, false));
    }

    @Test
    @DisplayName("EP_06: Standard Partition, With Debt, Valid Income")
    void testEP_Standard_Debt_Valid() {
        assertTrue(validator.isEligible(35, 6000, 700, true));
    }

    @Test
    @DisplayName("EP_07: Standard Partition, With Debt, Invalid Income")
    void testEP_Standard_Debt_Invalid() {
        assertFalse(validator.isEligible(35, 4000, 700, true));
    }

    // --- GRUP 4: Low Score (Score < 600) ---

    @Test
    @DisplayName("EP_08: Low Score Partition, Valid (High Income, No Debt)")
    void testEP_LowScore_Valid() {
        assertTrue(validator.isEligible(35, 12000, 500, false));
    }

    @Test
    @DisplayName("EP_09: Low Score Partition, Invalid (Has Debt)")
    void testEP_LowScore_HasDebt() {
        // Even with huge income, debt disqualifies low score
        assertFalse(validator.isEligible(35, 12000, 500, true));
    }

    @Test
    @DisplayName("EP_10: Low Score Partition, Invalid (Income too low)")
    void testEP_LowScore_LowIncome() {
        assertFalse(validator.isEligible(35, 8000, 500, false));
    }
}