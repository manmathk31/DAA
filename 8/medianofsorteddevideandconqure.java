
class medianofsorteddevideandconqure {

    static double getmedian(int[] a, int s, int n) {

        if (n % 2 == 0) {
           
            return (a[s+n/2-1] + a[s+n/2]) / 2.0;
        }

        return a[s+n/2];
    }

    static double findmedian(int[] a, int[] b, int s1, int s2, int n) {

        if (n == 1) {
            return (a[s1] + b[s2]) / 2.0;
        }

        if (n == 2) {
            return (Math.max(a[s1], b[s2]) +
                    Math.min(a[s1+1], b[s2+1])) / 2.0;
        }

        double m1 = getmedian(a, s1, n);
        double m2 = getmedian(b, s2, n);

        if (m1 == m2) {
            return m1;
        }

        if (m1 < m2) {

            if (n % 2 == 0) {
                return findmedian(a, b, s1+n/2-1, s2,
                                  n-n/2+1);
            }

            return findmedian(a, b, s1+n/2, s2,
                              n-n/2);

        } else {

            if (n % 2 == 0) {
               
                return findmedian(a, b, s1, s2+n/2-1,
                                  n-n/2+1);
            }

            // corrected
            return findmedian(a, b, s1, s2+n/2,
                              n-n/2);
        }
    }

    public static void main(String[] args) {

        int[] a = {1, 3, 8, 9, 15};
        int[] b = {7, 11, 18, 19, 21};

        int n = a.length;

        System.out.println(findmedian(a, b, 0, 0, n));
    }
}
