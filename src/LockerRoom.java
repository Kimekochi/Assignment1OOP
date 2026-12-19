public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        lockers = new Locker[capacity];
        count = 0;
    }

    public String addLocker(int size) {
        if (count >= lockers.length) {
            return "Error: no more space for lockers";
        }
        if (size < 1 || size > 100) {
            return "Error: a locker size must be 1-100";
        }

        int number = count + 1;
        lockers[count] = new Locker(number, size);
        count++;
        return "Locker " + number + " (" + size + " l): free";
    }

    public String put(Student student) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(student.getName())) {
                return "Error: " + student.getName() + " already has a locker";
            }
        }

        Locker bestLocker = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree() && l.getSize() >= student.getBagSize()
                    && (bestLocker == null || l.getSize() < bestLocker.getSize())) {
                bestLocker = l;
            }
        }
        if (bestLocker == null) {
            return "Error: no free locker for " + student.getName();
        }
        bestLocker.put(student);
        return student.getName() + " -> locker " + bestLocker.getNumber() + " (" + bestLocker.getSize() + " l)";
    }

    public String take(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                lockers[i].take();
                return name + " took the bag from locker " + lockers[i].getNumber();
            }
        }
        return "Error: " + name + " has no locker";
    }

    public String where(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return name + ": locker " + lockers[i].getNumber();
            }
        }
        return "Error: " + name + " has no locker";
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
            } else {
                Student s = lockers[i].getOwner();
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): "
                        + s.getName() + ", bag " + s.getBagSize() + " l");
            }
        }
    }

    public void printReport() {
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
                freeVolume = freeVolume + lockers[i].getSize();
            } else {
                Student s = lockers[i].getOwner();
                int empty = lockers[i].getEmptySpace();
                System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): "
                        + s.getName() + ", bag " + s.getBagSize() + " l, empty " + empty + " l");
                occupiedCount = occupiedCount + 1;
                occupiedVolume = occupiedVolume + lockers[i].getSize();
                bagsVolume = bagsVolume + s.getBagSize();
                emptyVolume = emptyVolume + empty;
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags "
                + bagsVolume + " l, empty " + emptyVolume + " l)");
    }
}