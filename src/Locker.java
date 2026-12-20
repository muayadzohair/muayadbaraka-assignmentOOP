public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }
    public boolean isFree() {
        return owner == null;
    }
    public void put(Student student) {
        if (!isFree()) {
            throw new IllegalStateException("Error: locker " + number + " is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("Error: bag does not fit in locker " + number);
        }
        owner = student;
    }
    public Student take() {
        Student s = owner;
        owner = null;
        return s;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public Student getOwner() {
        return owner;
    }
}