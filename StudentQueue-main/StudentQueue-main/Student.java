public class Student {
    public String id;
    public String name;
    public double marks;
    //store student ID, name and marks
    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        //initialize id, name, marks
    }

    public String getRank() {
        if (marks < 5) return "Fail";
        if (marks < 6.5) return "Medium";
        if (marks < 7.5) return "Good";
        if (marks < 9) return "Very Good";
        return "Excellent";
        // classify performance based on marks
    }

    public void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Marks: " + marks +
                ", Rank: " + getRank());
    }
}
