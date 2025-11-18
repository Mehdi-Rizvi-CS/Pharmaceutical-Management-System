//calling MedicideDAO class methods to call all functions and backend of the functions
class PharmacyService {
    private MedicineDAO medicineDAO;
    private double totalBill; // Added to track purchases

    public PharmacyService(MedicineDAO medicineDAO) {
        this.medicineDAO = medicineDAO;
        this.totalBill = 0.0;
    }

    // Method to add medicine
    public void addMedicine(Medicine medicine) {
        medicineDAO.addMedicine(medicine);
        System.out.println("Medicine added successfully.");
    }

    // Display all medicines
    public void displayAllMedicines() {
        LinkedList medicines = medicineDAO.getAllMedicines();
        if (medicines == null || medicines.getSize() == 0) {
            System.out.println("No medicines available.");
            return;
        }
        Medicine[] medicinesArray = medicines.getMedicines();
        //using for each loop to print the data according to function
        for (Medicine medicine : medicinesArray) {
            System.out.println(medicine);
        }
    }


    // Search for a medicine by name
    public void searchMedicine(String name) {
        LinkedList result = medicineDAO.searchMedicineByName(name);
        Medicine[] medicinesArray = result.getMedicines();
        if (medicinesArray.length == 0) {
            System.out.println("No medicines found.");
        } else {
            //using for each loop to print the data according to function
            for (Medicine medicine : medicinesArray) {
                System.out.println(medicine);
            }
        }
    }

    // Purchase medicine
    public void purchaseMedicine(int id, int quantity) {
        Medicine medicine = medicineDAO.getMedicineById(id);
       if(quantity==0){
           System.out.println("Enter the quantity of medicine.");
           return;
       }
        if (medicine != null && medicine.getQuantity() >= quantity) {
            double totalCost = medicine.getPrice() * quantity;
            totalBill += totalCost; // Track total bill
            medicine.setQuantity(medicine.getQuantity() - quantity);
            System.out.println("Purchase successful! Total cost: $" + totalCost);
        } else {
            System.out.println("Medicine not available or insufficient stock.");
        }
    }

    // Print total bill
    public void printTotalBill() {
        System.out.println("Total bill for all purchases: $" + totalBill);
    }

    // Delete medicine
    public void deleteMedicine(String name) {
        boolean deleted = medicineDAO.deleteMedicineByName(name);
        if (deleted) {
            System.out.println("Medicine deleted successfully.");
        } else {
            System.out.println("Medicine not found.");
        }
    }
    public LinkedList getAllMedicines() {
        return this.getAllMedicines(); // Return the existing list
    }
}
