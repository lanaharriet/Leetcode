// Last updated: 12/28/2026, 12:02:42 PM
class Solution {
    private static final int MOD = 1_000_000_007;

    public int checkRecord(int n) {
        long[] dp = new long[]{1, 0, 0, 0, 0, 0};

        long[][] mat = {
            {1, 1, 1, 0, 0, 0},
            {1, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0},
            {1, 1, 1, 1, 1, 1},
            {0, 0, 0, 1, 0, 0},
            {0, 0, 0, 0, 1, 0}
        };

        long[][] pow = matrixPower(mat, n);

        long total = 0;
        for (int i = 0; i < 6; i++) {
            total = (total + pow[i][0]) % MOD;
        }

        return (int) total;
    }

    private long[][] matrixPower(long[][] base, int exp) {
        long[][] res = new long[6][6];
        for (int i = 0; i < 6; i++) {
            res[i][i] = 1;
        }

        while (exp > 0) {
            if ((exp & 1) == 1) {
                res = multiply(res, base);
            }
            base = multiply(base, base);
            exp >>= 1;
        }

        return res;
    }

    private long[][] multiply(long[][] a, long[][] b) {
        long[][] c = new long[6][6];
        for (int i = 0; i < 6; i++) {
            for (int k = 0; k < 6; k++) {
                if (a[i][k] == 0) continue;
                for (int j = 0; j < 6; j++) {
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % MOD;
                }
            }
        }
        return c;
    }
}