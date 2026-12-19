public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize){
        if(name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("Error: student name can't be empty.");
        }
        this.name = name.trim();
        setBagSize(bagSize);
    }

    public void setBagSize(int size){
        if(size < 1 || size > 100){
            throw new IllegalArgumentException("Error: a bag must be 1-100l.");
        }
        this.bagSize = size;
    }

    public String getName(){
        return name;
    }

    public int getBagSize(){
        return bagSize;
    }
}
