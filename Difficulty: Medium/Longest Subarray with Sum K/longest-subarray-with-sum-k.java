import java.util.*;
import java.lang.*;
class Solution {
    public int longestSubarray(int[] a, int sum) {
        // code here
        HashMap<Long,Integer> hm=new HashMap<>();
                      long s=0;
                     int max_l=0;
                      for(int i=0;i<a.length;i++)
                      {
                          s+=a[i];
                          if(s==sum)
                          {
                              max_l=Math.max(max_l,i+1);
                          }
                          if(hm.containsKey(s-sum))
                          {
                            max_l=Math.max(max_l,i-hm.get(s-sum));
                          }
                          hm.putIfAbsent(s,i);
                      }
                      return max_l;
    }
}
