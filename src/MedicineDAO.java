public interface MedicineDAO {
    void addMedicine(Medicine medicine);
    Medicine getMedicineById(int id);
    LinkedList searchMedicineByName(String name);
    void updateMedicineStock(int id, int quantity);
    LinkedList getAllMedicines();
    boolean deleteMedicineByName(String name); // Added method for deletion
}
