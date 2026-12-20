import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (RuntimeException e) {
            System.out.println("Error: the first line must be the number of lockers");
            return;
        }
        if (n < 1) {
            System.out.println("Error: the first line must be the number of lockers");
            return;
        }
        String[] sizeWords = scanner.hasNextLine() ? scanner.nextLine().trim().split("\\s+") : new String[0];
        LockerRoom room = new LockerRoom(n);
        int[] sizes = new int[n];
        int valid = 0;
        for (int i = 0; i < n && i < sizeWords.length; i++) {
            try {
                int size = Integer.parseInt(sizeWords[i]);
                room.addLocker(size);
                sizes[valid] = size;
                valid++;
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        room.printStatus();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] words = line.split("\\s+");

            try {
                if (words[0].equals("put") && words.length == 3) {
                    int bag = Integer.parseInt(words[2]);
                    Student student = new Student(words[1], bag);
                    Locker l = room.put(student);
                    System.out.println(student.getName() + " -> locker " + l.getNumber()
                            + " (" + l.getSize() + " l)");
                } else if (words[0].equals("take") && words.length == 2) {
                    Locker l = room.take(words[1]);
                    System.out.println(words[1] + " took the bag from locker " + l.getNumber());
                } else if (words[0].equals("where") && words.length == 2) {
                    System.out.println(words[1] + ": locker " + room.where(words[1]));
                } else if (words[0].equals("status")) {
                    room.printStatus();
                } else if (words[0].equals("report")) {
                    room.printReport();
                } else if (words[0].equals("day") && words.length == 2) {
                    runDay(words[1], sizes, valid);
                } else if (words[0].equals("exit")) {
                    break;
                } else {
                    System.out.println("Error: wrong command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: a bag size must be a number");
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
    private static void runDay(String barcode, int[] sizes, int valid) {
        if (!barcode.matches("\\d{6}")) {
            System.out.println("Error: barcode must be 6 digits");
            return;
        }
        LockerRoom room = new LockerRoom(valid > 0 ? valid : 1);
        for (int i = 0; i < valid; i++) {
            room.addLocker(sizes[i]);
        }
        for (int i = 0; i < 6; i++) {
            int bag = (barcode.charAt(i) - '0' + 1) * 5;
            tryPut(room, "S" + (i + 1), bag);
        }
        tryTake(room, "S2");
        tryTake(room, "S5");
        tryPut(room, "S7", 40);
        tryPut(room, "S8", 15);

        room.printReport();
    }
    private static void tryPut(LockerRoom room, String name, int bag) {
        try {
            Locker l = room.put(new Student(name, bag));
            System.out.println(name + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void tryTake(LockerRoom room, String name) {
        try {
            Locker l = room.take(name);
            System.out.println(name + " took the bag from locker " + l.getNumber());
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}