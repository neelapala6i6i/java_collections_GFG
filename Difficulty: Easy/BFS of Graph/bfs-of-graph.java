class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
       ArrayList<Integer> a=new ArrayList<>();
       Queue<Integer> q=new LinkedList<>();
       boolean b[]=new boolean[adj.size()];
       q.add(0);
       b[0]=true;
       while(!q.isEmpty())
       {
           int c=q.poll();
           a.add(c);
           for(int x:adj.get(c))
           {
               if(!b[x])
               {
                   b[x]=true;
                   q.add(x);
               }
           }
       }
       return a;
    }
}