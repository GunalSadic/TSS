import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class MCDCTests {

    LoanEligiblityCalculator validator = new LoanEligiblityCalculator();

    // --- DECISION 1: Age Boundaries (A || B) ---

    @Test
    @DisplayName("MC_01: Independența limitei inferioare (Age < 18)")
    void testMCDC_AgeLowerLimit() {
        // Input 17 -> False. (Contrast cu un caz valid de 18+ care ar merge mai departe)
        assertFalse(validator.isEligible(17, 5000, 850, false));
    }

    @Test
    @DisplayName("MC_02: Independența limitei superioare (Age > 70)")
    void testMCDC_AgeUpperLimit() {
        // Input 71 -> False.
        assertFalse(validator.isEligible(71, 5000, 850, false));
    }

    // --- DECISION 2: VIP Logic (C && D) ---

    @Test
    @DisplayName("MC_03: VIP Base Case (Ambele True)")
    void testMCDC_VIP_True() {
        // Score > 800 && Income >= 3000
        assertTrue(validator.isEligible(30, 3000, 850, true));
    }

    @Test
    @DisplayName("MC_04: VIP Score Independence (C=False)")
    void testMCDC_VIP_ScoreFalse() {
        // Score 800 nu e > 800. Pică VIP.
        // Fiindcă are datorii și venit < 5000, va returna False în Rule 3.
        assertFalse(validator.isEligible(30, 3000, 800, true));
    }

    @Test
    @DisplayName("MC_05: VIP Income Independence (D=False)")
    void testMCDC_VIP_IncomeFalse() {
        // Income 2999 nu e >= 3000. Pică VIP.
        // Similar, pică și Rule 3.
        assertFalse(validator.isEligible(30, 2999, 850, true));
    }

    // --- DECISION 3: Standard Rules (Nested Logic) ---

    @Test
    @DisplayName("MC_06: Rule 3 (Debt=True) -> Income Pass")
    void testMCDC_R3_Debt_Pass() {
        // Score 700, Debt True -> Pragul e 5000
        assertTrue(validator.isEligible(30, 5000, 700, true));
    }

    @Test
    @DisplayName("MC_07: Rule 3 (Debt=True) -> Income Fail")
    void testMCDC_R3_Debt_Fail() {
        // Score 700, Debt True -> 4999 e sub prag
        assertFalse(validator.isEligible(30, 4999, 700, true));
    }

    @Test
    @DisplayName("MC_08: Rule 3 (Debt=False) -> Income Pass")
    void testMCDC_R3_NoDebt_Pass() {
        // Score 700, Debt False -> Pragul e 2500
        assertTrue(validator.isEligible(30, 2500, 700, false));
    }

    @Test
    @DisplayName("MC_09: Rule 3 (Debt=False) -> Income Fail")
    void testMCDC_R3_NoDebt_Fail() {
        // Score 700, Debt False -> 2499 e sub prag
        assertFalse(validator.isEligible(30, 2499, 700, false));
    }

    // --- DECISION 4: High Risk Logic (!G && H) ---

    @Test
    @DisplayName("MC_10: High Risk Base Case (Ambele True)")
    void testMCDC_HighRisk_Pass() {
        // Score < 600. No Debt. High Income.
        assertTrue(validator.isEligible(30, 10000, 500, false));
    }

    @Test
    @DisplayName("MC_11: High Risk Debt Independence (G=True -> !G=False)")
    void testMCDC_HighRisk_DebtFail() {
        // Are datorii -> Respins automat la High Risk
        assertFalse(validator.isEligible(30, 10000, 500, true));
    }

    @Test
    @DisplayName("MC_12: High Risk Income Independence (H=False)")
    void testMCDC_HighRisk_IncomeFail() {
        // Nu are datorii, dar venitul 9999 e sub 10000
        assertFalse(validator.isEligible(30, 9999, 500, false));
    }
}