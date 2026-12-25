class Solution {
    public int substrCount(String s, int k) {
        // code here
        int l=0,r=0,n=s.length(),c=0,c1=0;
        HashMap<Character,Integer> hm=new HashMap<>();
        while(r<n)
        {
            hm.put(s.charAt(r),hm.getOrDefault(s.charAt(r),0)+1);
            c++;
            if(c==k)
            {
                if(hm.size()==k-1)
                {
                    c1++;
                }
                hm.put(s.charAt(l),hm.get(s.charAt(l))-1);
                if(hm.get(s.charAt(l))==0)
                {
                    hm.remove(s.charAt(l));
                }
                c--;
                l++;
            }
            r++;
            
        }
        return c1;
    }
}