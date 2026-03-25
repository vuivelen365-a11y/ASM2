package studentmanager;

public class Student {

    private String id;
    private String name;
    private double marks;
    private String rank;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    private String calculateRank(double m) {
        if (m < 5) return "Fail";
        else if (m < 6.5) return "Medium";
        else if (m < 7.5) return "Good";
        else if (m < 9) return "Very Good";
        else return "Excellent";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + marks + " | " + rank;
    }
}