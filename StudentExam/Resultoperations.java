package StudentExam;
import java.sql.SQLException;

public interface Resultoperations {
    void insertResult(StudentResult s) throws SQLException;
    void retrieveResult(int studentId) throws SQLException;
    void updateMarks(int resultId, int marks) throws SQLException;
}