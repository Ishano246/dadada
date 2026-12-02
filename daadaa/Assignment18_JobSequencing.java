import java.util.Arrays;
import java.util.Scanner;

public class Assignment18_JobSequencing {
    static class Job {
        String id;
        int deadline, profit;
        Job(String id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();
        Job[] jobs = new Job[n];
        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Job ID, Deadline, Profit: ");
            String id = sc.next();
            int dl = sc.nextInt();
            int pr = sc.nextInt();
            jobs[i] = new Job(id, dl, pr);
            maxDeadline = Math.max(maxDeadline, dl);
        }

        Arrays.sort(jobs, (a, b) -> Integer.compare(b.profit, a.profit));

        String[] slots = new String[maxDeadline + 1];
        int totalProfit = 0;

        for (Job job : jobs) {
            for (int t = job.deadline; t >= 1; t--) {
                if (slots[t] == null) {
                    slots[t] = job.id;
                    totalProfit += job.profit;
                    break;
                }
            }
        }

        System.out.print("Scheduled jobs (by time slot): ");
        for (int t = 1; t <= maxDeadline; t++) {
            if (slots[t] != null) System.out.print(slots[t] + " ");
        }
        System.out.println("\nMaximum Profit: " + totalProfit);
        System.out.println("Time Complexity: O(n * maxDeadline) [sorting O(n log n)]");
        sc.close();
    }
}