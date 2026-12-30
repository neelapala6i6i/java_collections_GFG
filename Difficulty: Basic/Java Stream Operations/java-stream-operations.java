class Solution {
    public double streamAverage(int[] a) {
        // code here
        return Arrays.stream(a).average().getAsDouble();
    }

    public int streamMin(int[] a) {
        // code here
        return Arrays.stream(a).min().getAsInt();
    }

        
    public int streamMax(int[] a) {
        // code here
        return Arrays.stream(a).max().getAsInt();
    }
        

    public int streamSum(int[] a) {
        // code here
       return Arrays.stream(a).sum();
        
    }

    public int streamFilter(int[] a) {
        // code here
        return Arrays.stream(a).filter(x->x%2!=0).max().orElse(-1);
    }
}