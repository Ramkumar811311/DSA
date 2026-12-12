class Solution {
    public static double FindMedian(int a[],int b[]){
        int n1=a.length;
        int n2=b.length;
        if (n1>n2) {
            return FindMedian(b, a);
        }
        int low=0;
        int high=n1;

        int left=(n1+n2+1)/2;

        while (low<=high) {
            int mid1=low+(high-low)/2;
            int mid2=left-mid1;

            int l1=Integer.MIN_VALUE;
            int l2=Integer.MIN_VALUE;
            int r1=Integer.MAX_VALUE;
            int r2=Integer.MAX_VALUE;

            if (mid1<a.length) {
                r1=a[mid1];
            }
            if (mid2<b.length) {
                r2=b[mid2];
            }
            if (mid1-1>=0) {
                l1=a[mid1-1];
            }
            if (mid2-1>=0) {
                l2=b[mid2-1];
            }

            if (l1<=r2 && l2<=r1) {
                if ((n1+n2)%2==0) {
                    return (double) (Math.max(l1, l2)+Math.min(r1, r2))/(2.0);
                }
                return Math.max(l1,l2);
            }

            if (l1>r2) {
                high=mid1-1;
            }
            else if (l2>r1) {
                low=mid1+1;
            }
        }
        return 0;
    }
    public double findMedianSortedArrays(int[] a, int[] b) {
        return FindMedian(a,b);
    }
}