package traingate.models;

/**
 * Enum-like class defining membership types and their prices.
 * Demonstrates encapsulation and constants.
 */
public class MembershipType {
    public static final String MONTHLY = "Monthly";
    public static final String QUARTERLY = "Quarterly";
    public static final String YEARLY = "Yearly";
    
    public static final double MONTHLY_PRICE = 1500.00;
    public static final double QUARTERLY_PRICE = 4000.00;
    public static final double YEARLY_PRICE = 15000.00;
    
    public static double getPrice(String type) {
        switch (type) {
            case MONTHLY:
                return MONTHLY_PRICE;
            case QUARTERLY:
                return QUARTERLY_PRICE;
            case YEARLY:
                return YEARLY_PRICE;
            default:
                return MONTHLY_PRICE;
        }
    }
    
    public static String[] getAllTypes() {
        return new String[]{MONTHLY, QUARTERLY, YEARLY};
    }
}
