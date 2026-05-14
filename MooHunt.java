import java.io.*;
import java.util.*;
public class MooHunt {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int k = sc.nextInt();
        int[][][] cnt = new int[n][n][n];
        for (int i = 0; i < k; i++) {
            int x = sc.nextInt() - 1;
            int y = sc.nextInt() - 1;
            int z = sc.nextInt() - 1;
            cnt[x][y][z]++;
        }
        int m = 1 << n;
        int[][] fx = new int[n][m];
        for (int x = 0; x < n; x++) {
            for (int y = 0; y < n; y++) {
                for (int z = 0; z < n; z++) {
                    int c = cnt[x][y][z];
                    if (c == 0) continue;
                    fx[x][(1 << y) | (1 << z)] += c;
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m;j++) {
                    if ((j & (1 << i)) != 0) {
                        fx[x][j] += fx[x][j ^ (1 << i)];
                    }
                }
            }
        }
        int f = m - 1;
        int max = 0;
        long c = 0;

        for (int i = 0; i < m; i++) {
            int t = f & (i ^ -1);
            int s = 0;

            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0) {
                    s += fx[j][t];
                }
            }

            if (s > max) {
                max = s;
                c = 1;
            } else if (s == max) {
                c++;
            }
        }

        System.out.println(max + " " + c);
    }
}
