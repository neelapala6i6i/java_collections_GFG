class Solution {
    public int maxOnes(int a[], int k) {
        // code here

        int n=a.length;
        int l=0,r=0,max=0;
        while(r<n)
        {
            if(a[r]==0)
            {
               k--;
                }
            while(k<0)
            {
                if(a[l]==0) 
                {
                  k++;
                }
                
                l++;
             }
              max=Math.max(max,r-l+1);
              r++;   
        }
        return max;
    }
}