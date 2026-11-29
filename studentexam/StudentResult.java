public class StudentResult {

    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    // Constructor
    public StudentResult(int studentId, String studentName,
                         String subject, int marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;

        this.result = marks >= 40 ? "Pass" : "Fail";
    }

    // Getters
    public int getResultId() {
        return resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    public String getResult() {
        return result;
    }

    // Setters
    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public void setMarks(int marks) {
        this.marks = marks;
        this.result = marks >= 40 ? "Pass" : "Fail";
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}