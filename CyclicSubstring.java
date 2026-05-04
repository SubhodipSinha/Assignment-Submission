import java.util.Scanner;
public class CyclicSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string S: ");
        String s = scanner.nextLine().trim();
        int n = s.length();
        if (n == 0) {
            System.out.println("Maximum sum: 0");
            scanner.close();
            return;
        }
        int maxSum = 0;
        int currentSum = 0;
        int left = 0;
        boolean[] seen = new boolean[26];
        for (int right = 0; right < 2 * n - 1; right++) {
            char rightChar = s.charAt(right % n);
            int rightVal = rightChar - 'a' + 1;
            while (seen[rightChar - 'a'] || (right - left >= n)) {
                char leftChar = s.charAt(left % n);
                seen[leftChar - 'a'] = false;
                currentSum -= (leftChar - 'a' + 1);
                left++;
            }
            seen[rightChar - 'a'] = true;
            currentSum += rightVal;
            if (left < n) {
                maxSum = Math.max(maxSum, currentSum);
            }
        }
        System.out.println("Output: " + maxSum);
        scanner.close();
    }
}