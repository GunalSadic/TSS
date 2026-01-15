import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class CEGTests {

    LoanEligiblityCalculator validator = new LoanEligiblityCalculator();

    @Test
    @DisplayName("CEG_1: Invalid Age causes immediate rejection")
    void testCEG_InvalidAge() {
        // C1 = False
        assertFalse(validator.isEligible(15, 50000, 850, false));
    }

    @Test
    @DisplayName("CEG_2: Rule 2 VIP Pass (Score > 800, Income >= 3000)")
    void testCEG_Rule2_Pass() {
        // C1=T, C2=T, C5=T
        assertTrue(validator.isEligible(30, 3000, 801, true)); // Debt ignored here
    }

    @Test
    @DisplayName("CEG_3: VIP Fall-through (Score > 800 but low income, saved by Rule 3)")
    void testCEG_VIP_Fallthrough() {
        // C1=T, C2=T, C5=False (2800 < 3000), but C7=True (2800 >= 2500)
        // Clientul e VIP la scor, dar sărac la venit. Trece prin Rule 3.
        assertTrue(validator.isEligible(30, 2800, 850, false));
    }

    @Test
    @DisplayName("CEG_4: Rule 3 Pass with Debt (Score >= 600, Income >= 5000)")
    void testCEG_Rule3_Debt_Pass() {
        // C1=T, C2=F, C3=T, C4=T, C6=T
        assertTrue(validator.isEligible(30, 5000, 700, true));
    }

    @Test
    @DisplayName("CEG_5: Rule 3 Fail with Debt (Score >= 600, Income < 5000)")
    void testCEG_Rule3_Debt_Fail() {
        // C1=T, C2=F, C3=T, C4=T, C6=F
        assertFalse(validator.isEligible(30, 4999, 700, true));
    }

    @Test
    @DisplayName("CEG_6: Rule 3 Pass No Debt (Score >= 600, Income >= 2500)")
    void testCEG_Rule3_NoDebt_Pass() {
        // C1=T, C2=F, C3=T, C4=F, C7=T
        assertTrue(validator.isEligible(30, 2500, 600, false));
    }

    @Test
    @DisplayName("CEG_7: Rule 3 Fail No Debt (Score >= 600, Income < 2500)")
    void testCEG_Rule3_NoDebt_Fail() {
        // C1=T, C2=F, C3=T, C4=F, C7=F
        assertFalse(validator.isEligible(30, 2499, 600, false));
    }

    @Test
    @DisplayName("CEG_8: Rule 4 High Risk Pass (Score < 600, No Debt, High Income)")
    void testCEG_Rule4_Pass() {
        // C1=T, C3=F, C4=F, C8=T
        assertTrue(validator.isEligible(30, 10000, 500, false));
    }

    @Test
    @DisplayName("CEG_9: Rule 4 High Risk Fail (Has Debt)")
    void testCEG_Rule4_Fail_Debt() {
        // C1=T, C3=F, C4=T (Debt blocks approval regardless of income)
        assertFalse(validator.isEligible(30, 15000, 500, true));
    }
}