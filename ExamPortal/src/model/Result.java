package model;


/** Score for the current learner. */
public class Result {
    private final String studentId;
    private final int total;
    private final int correct;

    public Result(String studentId, int total, int correct) {
        this.studentId = studentId;
        this.total = total;
        this.correct = correct;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getTotal() {
        return total;
    }

    public int getCorrect() {
        return correct;
    }

    public int incorrect() {
        return total - correct;
    }

    public double percentage() {
        return correct * 100.0 / total;
    }
}
