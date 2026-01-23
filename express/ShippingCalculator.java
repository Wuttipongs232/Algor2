/**
 * Shipping Cost Calculator System
 * คำนวณค่าจัดส่งสินค้าตามน้ำหนัก ปลายทาง และบริการเสริม
 */
public class ShippingCalculator {

    // Destination types
    public enum Destination {
        BANGKOK_METRO,  // กรุงเทพฯ และปริมณฑล
        PROVINCIAL      // ต่างจังหวัด
    }

    // Shipping rates for Bangkok & Metropolitan Area (in Baht)
    private static final double BANGKOK_RATE_0_1_KG = 40.0;
    private static final double BANGKOK_RATE_1_3_KG = 60.0;
    private static final double BANGKOK_RATE_3_5_KG = 80.0;
    private static final double BANGKOK_RATE_OVER_5_KG = 100.0;

    // Shipping rates for Provincial areas (in Baht)
    private static final double PROVINCIAL_RATE_0_1_KG = 60.0;
    private static final double PROVINCIAL_RATE_1_3_KG = 90.0;
    private static final double PROVINCIAL_RATE_3_5_KG = 120.0;
    private static final double PROVINCIAL_RATE_OVER_5_KG = 150.0;

    // Additional charges and discounts
    private static final double EXPRESS_FEE = 30.0;
    private static final double VIP_DISCOUNT_RATE = 0.20; // 20% discount

    /**
     * Calculate base shipping cost based on weight and destination
     * @param weight Weight in kilograms
     * @param destination Destination type (BANGKOK_METRO or PROVINCIAL)
     * @return Base shipping cost in Baht
     */
    public double calculateBaseCost(double weight, Destination destination) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0");
        }

        if (destination == Destination.BANGKOK_METRO) {
            return calculateBangkokRate(weight);
        } else {
            return calculateProvincialRate(weight);
        }
    }

    /**
     * Calculate shipping rate for Bangkok & Metropolitan Area
     */
    private double calculateBangkokRate(double weight) {
        if (weight <= 1) {
            return BANGKOK_RATE_0_1_KG;
        } else if (weight <= 3) {
            return BANGKOK_RATE_1_3_KG;
        } else if (weight <= 5) {
            return BANGKOK_RATE_3_5_KG;
        } else {
            return BANGKOK_RATE_OVER_5_KG;
        }
    }

    /**
     * Calculate shipping rate for Provincial areas
     */
    private double calculateProvincialRate(double weight) {
        if (weight <= 1) {
            return PROVINCIAL_RATE_0_1_KG;
        } else if (weight <= 3) {
            return PROVINCIAL_RATE_1_3_KG;
        } else if (weight <= 5) {
            return PROVINCIAL_RATE_3_5_KG;
        } else {
            return PROVINCIAL_RATE_OVER_5_KG;
        }
    }

    /**
     * Calculate total shipping cost with all options
     * @param weight Weight in kilograms
     * @param destination Destination type
     * @param isExpress Whether express service is selected
     * @param isVip Whether customer is a VIP member
     * @return ShippingResult containing cost breakdown
     */
    public ShippingResult calculateTotalCost(double weight, Destination destination, 
                                              boolean isExpress, boolean isVip) {
        // Calculate base cost
        double baseCost = calculateBaseCost(weight, destination);
        
        // Add express fee if selected
        double expressFee = isExpress ? EXPRESS_FEE : 0;
        
        // Calculate subtotal before discount
        double subtotal = baseCost + expressFee;
        
        // Calculate VIP discount
        double discount = isVip ? subtotal * VIP_DISCOUNT_RATE : 0;
        
        // Calculate final total
        double totalCost = subtotal - discount;
        
        return new ShippingResult(baseCost, expressFee, discount, totalCost);
    }

    /**
     * Inner class to hold shipping cost breakdown
     */
    public static class ShippingResult {
        private final double baseCost;
        private final double expressFee;
        private final double discount;
        private final double totalCost;

        public ShippingResult(double baseCost, double expressFee, double discount, double totalCost) {
            this.baseCost = baseCost;
            this.expressFee = expressFee;
            this.discount = discount;
            this.totalCost = totalCost;
        }

        public double getBaseCost() {
            return baseCost;
        }

        public double getExpressFee() {
            return expressFee;
        }

        public double getDiscount() {
            return discount;
        }

        public double getTotalCost() {
            return totalCost;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("\n========================================\n");
            sb.append("         SHIPPING COST SUMMARY          \n");
            sb.append("========================================\n");
            sb.append(String.format("Base Shipping Cost:    %,.2f Baht\n", baseCost));
            if (expressFee > 0) {
                sb.append(String.format("Express Service Fee:   %,.2f Baht\n", expressFee));
            }
            if (discount > 0) {
                sb.append(String.format("VIP Discount (20%%):   -%,.2f Baht\n", discount));
            }
            sb.append("----------------------------------------\n");
            sb.append(String.format("TOTAL COST:            %,.2f Baht\n", totalCost));
            sb.append("========================================\n");
            return sb.toString();
        }
    }
}
