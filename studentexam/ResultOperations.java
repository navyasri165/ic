import java.util.List;

public interface ResultOperations {

    void insertResult(StudentResult student);

    void retrieveResults(int studentId);

    void updateMarks(int resultId, int newMarks);

}