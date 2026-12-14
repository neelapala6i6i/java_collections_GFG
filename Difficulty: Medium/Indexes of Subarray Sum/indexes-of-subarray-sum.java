class Solution {
    static ArrayList<Integer> subarraySum(int[] a, int t) {
        // code here
        int l=0,r=0,s=0;
        while(r<a.length)
        {
        s+=a[r++];
        while(s>t &&l<r)
        {
        s-=a[l];
        l++;
        }
        if(s==t && l<r)
          return new ArrayList<>(Arrays.asList(l+1, r));
        }
         return new ArrayList<>(Arrays.asList(-1));
        }

    
}
