import java.util.Scanner;

class Change {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Paid Amount:");
        int paid = sc.nextInt();
        System.out.println("Enter Ticket Price:");
        int fare = sc.nextInt();
        sc.close();
        if (paid < fare) {
            System.out.println("Insufficient Amount");
            return;
        }
        int change = paid - fare;
        int remain = change;
        int[] notes = { 500, 200, 100, 50, 20, 10, 5, 2, 1 };
        StringBuilder breakdown = new StringBuilder();
        for (int denom : notes) {
            int count = remain / denom;
            remain %= denom;

            if (count > 0) {
                if (breakdown.length() > 0) {
                    breakdown.append(" | ");
                }
                breakdown.append(denom).append("x").append(count);
            }
        }
        if (change == 0)
            System.out.println("No change Required");
        else
            System.out.println(change + " " + breakdown);

    }
}