
class Student {

    
    private String name;
    private double marks;

 
    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    
    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

 
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String calculateGrade() {
        if (marks >= 90)
            return "A";
        else if (marks >= 75)
            return "B";
        else if (marks >= 60)
            return "C";
        else
            return "F";
    }
}



class GraduateStudent extends Student {

    private double bonus = 5; // Extra bonus marks

    public GraduateStudent(String name, double marks) {
        super(name, marks);
    }


    @Override
    public String calculateGrade() {

        double totalMarks = getMarks() + bonus;

        if (totalMarks >= 90)
            return "A";
        else if (totalMarks >= 75)
            return "B";
        else if (totalMarks >= 60)
            return "C";
        else
            return "F";
    }
}



public class STUDENTGRADE {

    public static void main(String[] args) {

        Student s1 = new Student("Ravi", 82);
        GraduateStudent g1 = new GraduateStudent("Anita", 82);

        System.out.println("Student Name: " + s1.getName());
        System.out.println("Marks: " + s1.getMarks());
        System.out.println("Grade: " + s1.calculateGrade());

        System.out.println("----------------------");

        System.out.println("Graduate Student Name: " + g1.getName());
        System.out.println("Marks (with bonus): " + (g1.getMarks() + 5));
        System.out.println("Grade: " + g1.calculateGrade());
    }
}