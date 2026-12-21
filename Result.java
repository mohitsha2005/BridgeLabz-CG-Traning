import java.util.Locale;

class Result {

    public static String evaluate(double[] marks, double score) {
        for (double mark : marks) {
            if (mark < 40.0) {
                return "Fail";
            }
        }
        if (score < 4.0) {
            return "Fail";
        }
        Boolean honors = true;
        for (double mark : marks) {
            if (mark < 50.0) {
                honors = false;
                break;
            }
        }
        if (score >= 8.5 && honors) {
            return "First Division with Distinction";
        }
        if (score >= 6.0) {
            return "First Division";
        }
        return "Pass";
    }

    public static void main(String[] args) {
        double[] marks = { 92.0, 88.0, 90.0 };
        double sum = 0.0;
        for (double mark : marks) {
            sum += mark;
        }
        double percentage = (sum / (marks.length * 100.0)) * 100.0;
        double score = percentage / 10.0;
        String Standing = evaluate(marks, score);
        System.out.printf(Locale.US, "Percentage:%2f%% | Score:%.2f/10 |Standing:%s%n", percentage, score, Standing);
    }
}
