import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class ArrayTransform {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        long[] a = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(st.nextToken());
        }
        long k = Long.parseLong(br.readLine().trim());
        long remainder = a[0] % k;
        for (int i = 1; i < n; i++) {
            if (a[i] % k != remainder) {
                System.out.println("-1");
                return;
            }
        }
        Arrays.sort(a);
        long median = a[n / 2];
        long totalOperations = 0;
        for (int i = 0; i < n; i++) {
            totalOperations += Math.abs(a[i] - median) / k;
        }
        System.out.println(totalOperations);
    }
}