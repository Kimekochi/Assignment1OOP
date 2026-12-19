public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size){
        if(number < 1){
            throw new IllegalArgumentException("Error: Locker number must eb positive");
        }
        if(size < 1 || size > 100){
            throw new IllegalArgumentException("Error: Locker size must be 1-100l.");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public boolean isFree(){
        return owner == null;
    }

    public boolean put(Student student){
        if(student == null || !isFree() || student.getBagSize() > size){
            return false;
        }
        this.owner = student;
        return true;
    }

    public Student take(){
        Student previousOwner = this.owner;
        this.owner = null;
        return previousOwner;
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
