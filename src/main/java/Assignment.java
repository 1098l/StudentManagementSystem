import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Getter
@Setter
@EqualsAndHashCode

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    /**
     * constructs an assignment with the name and weight.
     * unique assignment ID is generated
     *
     * @param assignmentName the name of the assignment
     * @param weight the percentage weight of the assignment
     */
    public Assignment(String assignmentName, double weight) {

        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the average of all non null student scores.
     *
     * @return the average score, or 0.0 if there are no scores
     */
    public double calcAssignmentAvg() {

        if (scores.isEmpty()) {
            return 0.0;
        }

        int total = 0;
        int count = 0;

        for (Integer score : scores) {

            if (score != null) {
                total += score;
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return (double) total / count;
    }

    /**
     * generates a random score for each student who has a score
     * placeholder in the list.
     * a random number from 0 to 10 determines the score range:
     *
     * Existing non null scores are not touched
     */
    public void generateRandomScore() {

        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {

            if (scores.get(i) == null) {

                int randomNumber = random.nextInt(11);
                int generatedScore;

                if (randomNumber == 0) {
                    generatedScore = random.nextInt(60);
                } else if (randomNumber <= 2) {
                    generatedScore = 60 + random.nextInt(10);
                } else if (randomNumber <= 4) {
                    generatedScore = 70 + random.nextInt(10);
                } else if (randomNumber <= 8) {
                    generatedScore = 80 + random.nextInt(10);
                } else {
                    generatedScore = 90 + random.nextInt(11);
                }

                scores.set(i, generatedScore);
            }
        }
    }

    /**
     * returns a string containing the assignment id, its name and weight
     *
     * @return a formatted string representing the assignment
     */
    @Override
    public String toString() {
        return "Assignment ID: " + assignmentId + ", Assignment Name: " + assignmentName
        + ", Weight: " + weight;
    }
}
