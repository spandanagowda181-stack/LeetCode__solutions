class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> Graph =new ArrayList<>();
        for(int i=0;i<n;i++){
            Graph.add(new ArrayList<>());
        }
        for(int[] edge: edges){
            Graph.get(edge[0]).add(edge[1]);
            Graph.get(edge[1]).add(edge[0]);
        }
        boolean[] visited=new boolean[n];
        dfs(source,destination,Graph,visited);
        return visited[destination];      
    }
    public void dfs(int s,int d,List<List<Integer>> Graph,boolean[] visited){
        visited[s]=true;
        if(s==d)
            return;
        for(int neighbour :Graph.get(s)){
            if(!visited[neighbour])
            dfs(neighbour,d,Graph,visited);   
        }
        
    }
}