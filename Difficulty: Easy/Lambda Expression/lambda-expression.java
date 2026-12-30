import java.util.function.IntUnaryOperator;
class Solution {
    public static int square(int n) {
        // code here
        IntUnaryOperator sqt=x->x*x;
        
        return sqt.applyAsInt(n);
    }
}