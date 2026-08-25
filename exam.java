package day6;

public class exam {

    public static void main(String[] args) {

        int[] marks = {35, 55, 65, 65, 80, 75};

        String[] exams = {
            "First Test",
            "Second Test",
            "Third Test",
            "Quarterly",
            "Half Yearly",
            "Annual"
        };

        int maxScore = 0;
        String bestExam = "";

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] > maxScore) {
                maxScore = marks[i];
                bestExam = exams[i];
            }
        }

        System.out.println("Maximum score: " + maxScore);
        System.out.println("Best Exam: " + bestExam);
    }
}