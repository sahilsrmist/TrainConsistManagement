import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagement - UC1: Initialize Train and Display Consist Summary
 * This class serves as the entry point for the Train Consist Management System.
 */
public class TrainConsistManagement {
    public static void main(String[] args) {
        // 1. Display Welcome Message
        System.out.println("==========================================");
        System.out.println("   === Train Consist Management App ===");
        System.out.println("==========================================\n");

        // 2. Initialize the Train Consist
        // We use the List interface for abstraction and ArrayList for dynamic resizing.
        // Currently, it is initialized as an empty list of Strings (representing Bogie IDs/Types).
        List<String> trainConsist = new ArrayList<>();

        // 3. Display Initial State
        System.out.println("Status: Initializing system...");
        System.out.println("Current Bogie Count: " + trainConsist.size());

        System.out.println("\nSystem Ready. Standing by for bogie attachment...");
    }
}
