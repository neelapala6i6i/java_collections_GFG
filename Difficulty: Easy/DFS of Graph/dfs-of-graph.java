class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        ArrayList<Integer> al=new ArrayList<Integer>();
        boolean b[]=new boolean[adj.size()];
    go(0,adj,b,al);
    return al;
    }
    public void go(int u,ArrayList<ArrayList<Integer>> adj,boolean[] b,ArrayList<Integer> res)
    {
        b[u]=true;
        res.add(u);
        for(int v:adj.get(u))
        {
            if(!b[v])
            {
                go(v, adj,b, res);
            }
        }
    }
        
    
    
}