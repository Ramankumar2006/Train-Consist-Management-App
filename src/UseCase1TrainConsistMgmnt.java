import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * MAIN CLASS - UseCase1TrainConsistMgmnt
 * ============================================================
 * * Description:
 * This class represents the entry point of the Train Consist
 * Management Application.
 * * @author Developer
 * @version 1.0
 */
public class UseCase1TrainConsistMgmnt {

    public static void main(String[] args) {
        // 1. Display welcome banner
        System.out.println("==========================================");
        System.out.println("   === Train Consist Management App ===");
        System.out.println("==========================================\n");

        // 2. Create a dynamic list to store train bogies
        // We use the List interface with ArrayList implementation
        List<String> trainConsist = new ArrayList<>();

        // 3. Display initial consist information
        System.out.println("Train initialized successfully...");

        // Display initial bogie count using size()
        System.out.println("Initial Bogie Count : " + trainConsist.size());

        // Prints the current state of the train (empty list)
        System.out.println("Current Train Consist : " + trainConsist);

        System.out.println("\nSystem ready for operations...");
    }
}