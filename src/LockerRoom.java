public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }
    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("Error: no space for more lockers");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }
    private Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            Student s = lockers[i].getOwner();
            if (s != null && s.getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
    public Locker put(Student student) {
        if (findByName(student.getName()) != null) {
            throw new IllegalStateException("Error: " + student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree() && l.getSize() >= student.getBagSize()) {
                // "<" keeps the smaller number when sizes are equal
                if (best == null || l.getSize() < best.getSize()) {
                    best = l;
                }
            }
        }
        if (best == null) {
            throw new IllegalStateException("Error: no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }
    public Locker take(String name) {
        Locker l = findByName(name);
        if (l == null) {
            throw new IllegalStateException("Error: " + name + " has no locker");
        }
        l.take();
        return l;
    }
    public int where(String name) {
        Locker l = findByName(name);
        if (l == null) {
            throw new IllegalStateException("Error: " + name + " has no locker");
        }
        return l.getNumber();
    }
    public void printStatus() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            String line = "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                line += "free";
            } else {
                line += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l";
            }
            System.out.println(line);
        }
    }
    public void printReport() {
        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bags = 0;
        int empty = 0;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            String line = "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                line += "free";
                freeVolume += l.getSize();
            } else {
                line += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize()
                        + " l, empty " + l.getEmptySpace() + " l";
                occupied++;
                occupiedVolume += l.getSize();
                bags += l.getOwner().getBagSize();
                empty += l.getEmptySpace();
            }
            System.out.println(line);
        }
        System.out.println("Occupied lockers: " + occupied + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bags
                + " l, empty " + empty + " l)");
    }
}