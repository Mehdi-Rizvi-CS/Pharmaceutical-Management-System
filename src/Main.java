import java.util.*;

public class Main {
    public static void main(String[] args) {
        MedicineDAO medicineDAO = new MedicineDAOImpl();
        PharmacyService pharmacyService = new PharmacyService(medicineDAO);

        Scanner scanner = new Scanner(System.in);
        String input;

        do {
            System.out.println("\n>>>-----------Pharmacy Management System----------<<<");
            System.out.println("1. Add Medicine");
            System.out.println("2. View All Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Purchase Medicine");
            System.out.println("5. Delete medicine");
            System.out.println("6. Print total bill");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            input = scanner.nextLine();
            if (input.equals("7")) {
                System.out.println("Exiting the system.");
                break;
            }
            switch (input) {
                case "1":
                    try {
                        System.out.print("Enter Medicine ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Medicine Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Manufacturer: ");
                        String manufacturer = scanner.nextLine();

                        System.out.print("Enter Price: ");
                        double price = Double.parseDouble(scanner.nextLine());

                        System.out.print("Enter Quantity: ");
                        int quantity = Integer.parseInt(scanner.nextLine());

                        Medicine medicine = new Medicine(id, name, manufacturer, price, quantity);
                        pharmacyService.addMedicine(medicine);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter numeric values where required.");
                    }
                    break;

                case "2":
                    pharmacyService.displayAllMedicines();
                    break;

                case "3":
                    System.out.print("Enter Medicine Name to Search: ");
                    String searchName = scanner.nextLine();
                    pharmacyService.searchMedicine(searchName);
                    break;

                case "4":
                    try {
                        System.out.print("Enter Medicine ID to Purchase: ");
                        int purchaseId = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Quantity: ");
                        int purchaseQuantity = Integer.parseInt(scanner.nextLine());

                        pharmacyService.purchaseMedicine(purchaseId, purchaseQuantity);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter numeric values where required.");
                    }
                    break;
                case "5":
                    System.out.print("Enter Medicine Name to Delete: ");
                    String deleteName = scanner.nextLine();
                    pharmacyService.deleteMedicine(deleteName);
                    break;
                case "6":
                    pharmacyService.printTotalBill();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (true);
    }
}