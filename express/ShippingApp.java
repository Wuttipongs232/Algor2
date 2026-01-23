import java.util.Scanner;

/**
 * Main Application for Shipping Cost Calculator
 * แอปพลิเคชันหลักสำหรับคำนวณค่าจัดส่งสินค้า
 */
public class ShippingApp {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final ShippingCalculator calculator = new ShippingCalculator();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║      SHIPPING COST CALCULATOR / ระบบคำนวณค่าจัดส่ง      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        boolean continueCalculation = true;
        
        while (continueCalculation) {
            try {
                // Get weight input
                double weight = getWeightInput();
                
                // Get destination input
                ShippingCalculator.Destination destination = getDestinationInput();
                
                // Get express service option
                boolean isExpress = getExpressInput();
                
                // Get VIP membership status
                boolean isVip = getVipInput();
                
                // Calculate and display result
                ShippingCalculator.ShippingResult result = 
                    calculator.calculateTotalCost(weight, destination, isExpress, isVip);
                
                // Display input summary
                displayInputSummary(weight, destination, isExpress, isVip);
                
                // Display cost breakdown
                System.out.println(result);
                
            } catch (IllegalArgumentException e) {
                System.out.println("\n[ERROR] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR] Invalid input. Please try again.");
            }
            
            // Ask to continue
            continueCalculation = askToContinue();
        }
        
        System.out.println("\nThank you for using Shipping Cost Calculator!");
        System.out.println("ขอบคุณที่ใช้บริการระบบคำนวณค่าจัดส่ง!");
        scanner.close();
    }

    /**
     * Get weight input from user
     */
    private static double getWeightInput() {
        System.out.println("\n----------------------------------------");
        System.out.print("Enter package weight (kg) / กรอกน้ำหนักพัสดุ (กก.): ");
        double weight = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer
        
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0 kg");
        }
        return weight;
    }

    /**
     * Get destination input from user
     */
    private static ShippingCalculator.Destination getDestinationInput() {
        System.out.println("\nSelect destination / เลือกปลายทาง:");
        System.out.println("  1. Bangkok & Metropolitan Area (กรุงเทพฯ และปริมณฑล)");
        System.out.println("  2. Provincial Area (ต่างจังหวัด)");
        System.out.print("Enter choice (1 or 2): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        
        switch (choice) {
            case 1:
                return ShippingCalculator.Destination.BANGKOK_METRO;
            case 2:
                return ShippingCalculator.Destination.PROVINCIAL;
            default:
                throw new IllegalArgumentException("Invalid destination choice");
        }
    }

    /**
     * Get express service option from user
     */
    private static boolean getExpressInput() {
        System.out.println("\nExpress service (+30 Baht)? / บริการด่วน (+30 บาท)?");
        System.out.println("  1. Yes (ใช่)");
        System.out.println("  2. No (ไม่)");
        System.out.print("Enter choice (1 or 2): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        
        return choice == 1;
    }

    /**
     * Get VIP membership status from user
     */
    private static boolean getVipInput() {
        System.out.println("\nAre you a VIP member (20% discount)? / เป็นสมาชิก VIP (ลด 20%)?");
        System.out.println("  1. Yes (ใช่)");
        System.out.println("  2. No (ไม่)");
        System.out.print("Enter choice (1 or 2): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        
        return choice == 1;
    }

    /**
     * Display input summary
     */
    private static void displayInputSummary(double weight, ShippingCalculator.Destination destination,
                                           boolean isExpress, boolean isVip) {
        System.out.println("\n========================================");
        System.out.println("           YOUR SHIPPING INFO           ");
        System.out.println("========================================");
        System.out.printf("Weight:       %.2f kg\n", weight);
        System.out.printf("Destination:  %s\n", 
            destination == ShippingCalculator.Destination.BANGKOK_METRO ? 
            "Bangkok & Metro (กรุงเทพฯ และปริมณฑล)" : "Provincial (ต่างจังหวัด)");
        System.out.printf("Express:      %s\n", isExpress ? "Yes (ใช่)" : "No (ไม่)");
        System.out.printf("VIP Member:   %s\n", isVip ? "Yes (ใช่)" : "No (ไม่)");
    }

    /**
     * Ask user if they want to continue
     */
    private static boolean askToContinue() {
        System.out.println("\n----------------------------------------");
        System.out.println("Calculate another shipment? / คำนวณอีกครั้ง?");
        System.out.println("  1. Yes (ใช่)");
        System.out.println("  2. No (ไม่)");
        System.out.print("Enter choice (1 or 2): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Clear buffer
        
        return choice == 1;
    }
}
