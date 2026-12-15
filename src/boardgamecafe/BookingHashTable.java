package boardgamecafe;

public class BookingHashTable {
    private Reservation[] table;
    private boolean[] isDeleted;
    private int capacity;
    private int size;

    public BookingHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new Reservation[capacity];
        this.isDeleted = new boolean[capacity];
        this.size = 0;
    }

    public Reservation[] getTable() {
        return table;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSize() {
        return size;
    }

    public int hashFunction(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash += key.charAt(i);
        }
        return hash % capacity;
    }

    public boolean insert(Reservation data) {
        if (size == capacity) {
            return false;
        }

        int initialIndex = hashFunction(data.kodeBooking);
        int currentIndex = initialIndex;
        int step = 0;

        while (table[currentIndex] != null) {
            step++;
            currentIndex = (initialIndex + step) % capacity;
        }

        table[currentIndex] = data;
        isDeleted[currentIndex] = false;
        size++;
        return true;
    }

    public Reservation search(String kodeBooking) {
        int initialIndex = hashFunction(kodeBooking);
        int currentIndex = initialIndex;
        int step = 0;

        while (step < capacity) {
            if (table[currentIndex] == null && !isDeleted[currentIndex]) {
                return null;
            }
            if (table[currentIndex] != null && table[currentIndex].kodeBooking.equalsIgnoreCase(kodeBooking)) {
                return table[currentIndex];
            }
            step++;
            currentIndex = (initialIndex + step) % capacity;
        }
        return null;
    }

    public Reservation delete(String kodeBooking) {
        int initialIndex = hashFunction(kodeBooking);
        int currentIndex = initialIndex;
        int step = 0;

        while (step < capacity) {
            if (table[currentIndex] == null && !isDeleted[currentIndex]) {
                return null;
            }
            if (table[currentIndex] != null && table[currentIndex].kodeBooking.equalsIgnoreCase(kodeBooking)) {
                Reservation removed = table[currentIndex];
                table[currentIndex] = null;
                isDeleted[currentIndex] = true;
                size--;
                return removed;
            }
            step++;
            currentIndex = (initialIndex + step) % capacity;
        }
        return null;
    }
}