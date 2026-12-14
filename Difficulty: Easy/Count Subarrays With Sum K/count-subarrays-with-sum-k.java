class Solution {
    public static int subArraySum(int[] arr, int sum) {
        // code here
        HashMap<Long,Integer> hm=new HashMap<>();
               long s=0;
               int c=0;
               for(int i=0;i<arr.length;i++)
               {
                   s+=arr[i];
                   if(s==sum)
                    {
                       c++;
                    }
                   else if(hm.containsKey(s-sum))
                   {
                       c+=hm.get(s-sum);
                   }
                   hm.put(s,hm.getOrDefault(s,0)+1);
               }
               return c;
    }
}
