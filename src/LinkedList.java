//using node class and medicine class as data holders and utilizing
//linked list functions for the programme

public class LinkedList {
    private Node head;

    // Constructor
    public LinkedList() {
        head = null;
    }

    // Add medicine to the linked list
    public void add(Medicine medicine) {
        Node newNode = new Node(medicine);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Get medicine by ID
    public Medicine getById(int id) {
        Node temp = head;
        while (temp != null) {
            if (temp.medicine.getId() == id) {
                return temp.medicine;
            }
            temp = temp.next;
        }
        return null;
    }

    // Search for medicines by name
    public LinkedList searchByName(String name) {
        LinkedList result = new LinkedList();
        Node temp = head;
        while (temp != null) {
            if (temp.medicine.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(temp.medicine);
            }
            temp = temp.next;
        }
        return result;
    }

    // Update medicine stock by ID
    public void updateStock(int id, int quantity) {
        Medicine medicine = getById(id);
        if (medicine != null) {
            medicine.setQuantity(quantity);
        }
    }

    // Delete medicine by name
    public boolean deleteByName(String name) {
        Node temp = head, prev = null;
        while (temp != null) {
            if (temp.medicine.getName().equalsIgnoreCase(name)) {
                if (prev == null) {
                    head = temp.next;
                } else {
                    prev.next = temp.next;
                }
                return true;
            }
            prev = temp;
            temp = temp.next;
        }
        return false;
    }

    // Convert LinkedList to array
    public Medicine[] getMedicines() {
        int size = getSize();
        Medicine[] medicinesArray = new Medicine[size];
        Node temp = head;
        int index = 0;
        while (temp != null) {
            medicinesArray[index++] = temp.medicine;
            temp = temp.next;
        }
        return medicinesArray;
    }

    // Get the size of the list
    int getSize() {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        return size;
    }
    public LinkedList getAllMedicines() {
        return this; // Return the current LinkedList instance
    }

}
