
import java.util.*;
public class PurchasingMilk {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        for (int i = 1; i < n; i++) {
            a[i] = Math.min(a[i], 2L * a[i - 1]);
        }
        int m = Math.min(n, 31);
        long[] c = Arrays.copyOf(a, m);
        for (int qi = 0; qi < q; qi++) {
            long x = sc.nextLong();
            long r = x;
            long cost = 0;
            long ans = Long.MAX_VALUE;
            for (int i = m - 1; i >= 0; i--) {
                long size = 1L << i;
                long take = r / size;
                if (take > 0) {
                    cost += take * c[i];
                    r -= take * size;
                }
                if (r > 0) {
                    ans = Math.min(ans, cost + a[i]);
                } else {
                    ans = Math.min(ans, cost);
                }
            }
            System.out.println(ans);
        }
    }
}