public class Student {
    private String studentName;
    private int studentId;
    private int studentMarks;

    public Student(int studentId,String studentName,int studentMarks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentMarks = studentMarks;
    }
    public int getStudentId(){
        return studentId;
    }

    public void setStudentMarks(int studentMarks) {
        this.studentMarks = studentMarks;
    }

    public void display(){
        System.out.println("Student Name :"+this.studentName);
        System.out.println("Student Id :"+studentId);
        System.out.println("Student Marks :"+studentMarks);
    }
}
