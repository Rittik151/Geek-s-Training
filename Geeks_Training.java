import java.util.*;

class Geeks_Training {
    public int maximumPoints(int mat[][]) {
        int n = mat.length;

        int a = mat[0][0];
        int b = mat[0][1];
        int c = mat[0][2];

        for(int i=1; i<n; i++){
            int d = Math.max(b, c) + mat[i][0];
            int e = Math.max(a, c) + mat[i][1];
            int f = Math.max(b, a) + mat[i][2];

            a = d;
            b = e;
            c = f;
        }

        return Math.max(a, Math.max(b, c));
    }
}