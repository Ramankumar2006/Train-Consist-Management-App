
public class UseCase15TrainConsistMgmnt {


    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }


    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) {
            this.shape = shape;
        }


        void assignCargo(String cargo) {
            try {
                System.out.println("-------------------------------------------");

                if (this.shape.equalsIgnoreCase("Rectangular") && cargo.equalsIgnoreCase("Petroleum")) {
                    throw new CargoSafetyException("Unsafe cargo assignment!");
                }

                this.cargo = cargo;
                System.out.println("Cargo assigned successfully -> " + cargo);

            } catch (CargoSafetyException e) {
                // Catches and handles the custom runtime exception
                System.out.println("Error: " + e.getMessage());
            } finally {
                // Executes finally block for logging/completion
                System.out.println("Cargo validation completed for " + this.shape + " bogie");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("UC15 - Safe Cargo Assignment");
        System.out.println("===========================================");

        // Test Case 1: Safe Assignment
        GoodsBogie cylindricalBogie = new GoodsBogie("Cylindrical");
        cylindricalBogie.assignCargo("Petroleum");

        System.out.println();

        // Test Case 2: Unsafe Assignment (Triggers Exception)
        GoodsBogie rectangularBogie = new GoodsBogie("Rectangular");
        rectangularBogie.assignCargo("Petroleum");

        System.out.println();
        System.out.println("UC15 runtime handling completed...");
    }
}