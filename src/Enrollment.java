public class Enrollment {
    



    private Student student;
    private Course course;

    public Enrollment(Student s,Course c){
        this.student=s;
        this.course=c;
    }

    public String getInfo(){
        return "Student: "+student.getName()+" Course: "+course.getName();
    }
}