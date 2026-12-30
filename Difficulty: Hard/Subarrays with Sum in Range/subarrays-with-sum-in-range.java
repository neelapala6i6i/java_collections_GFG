class Solution {
    public int countSubarray(int[] a, int l, int r) {
        // code heret
        return (int) (countAtMost(a,r) - countAtMost(a,l-1));
    }
        private long countAtMost(int[] a,long r)
        {
        int s=0,c=0,l1=0,n=a.length;
        for(int r1=0;r1<n;r1++)
        {
            s+=a[r1];
            while(s>r)
            {
                s-=a[l1++];
            }
           c+=r1-l1+1;
        }
        return c;
        }
    
}