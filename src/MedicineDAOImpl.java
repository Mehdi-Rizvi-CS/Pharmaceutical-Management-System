//implementing medicineDAO interface to call abstract functions
//using linked list class to call all the functions to programme them and make them runnable
public class MedicineDAOImpl implements MedicineDAO {
    //making a linked list to call the class and use its functions to completely use the functions of the class
    private LinkedList medicines = new LinkedList();

    @Override
    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
    }

    @Override
    public Medicine getMedicineById(int id) {
        return medicines.getById(id);
    }

    @Override
    public LinkedList searchMedicineByName(String name) {
        return medicines.searchByName(name);
    }

    @Override
    public void updateMedicineStock(int id, int quantity) {
        medicines.updateStock(id, quantity);
    }

    @Override
    public LinkedList getAllMedicines() {
        return medicines.getAllMedicines(); // Retrieve and return the LinkedList instance
    }
    @Override
    public boolean deleteMedicineByName(String name) {
        return medicines.deleteByName(name);
    }
}
