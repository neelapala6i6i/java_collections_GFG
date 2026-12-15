class Solution {
    public ArrayList<ArrayList<Integer>> printGraph(int v, int edges[][]) {
        // code here
        ArrayList<ArrayList<Integer>> al=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<v;i++)
        {
            al.add(new ArrayList<>());
        }
        for(int e[]:edges)
        {
            al.get(e[0]).add(e[1]);
            al.get(e[1]).add(e[0]);
        }
        return al;
        
    }
}