public class EquivalentMutant {
    public boolean isEligible(int age, int income, int creditScore, boolean hasExistingDebt)
    {
        if (age < 18 || age > 70) {
            return false;
        }
        if (creditScore > 800 && income >= 3000) {
            return true;
        }

        if (creditScore >= 600) {
            if (hasExistingDebt) {
                return income >= 5000;
            }
            else
            {
                return income >= 2500;
            }
        }
        return !hasExistingDebt & income >= 10000;          // changed && to &
    }
}
