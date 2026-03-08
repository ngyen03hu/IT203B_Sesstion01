public class bt3 {
    private int age;

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuoi khong the am!");
        } else {
            this.age = age;
        }
    }

    public int getAge() {
        return this.age;
    }
}
