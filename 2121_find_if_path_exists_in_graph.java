class Solution {
    public boolean BFS(ArrayList<ArrayList<Integer>> adj,boolean[] visited, int st,int des){
        Queue<Integer> q = new LinkedList<>();

        q.add(st);
        visited[st] = true;
        while(!q.isEmpty()){
            int curr = q.poll();
            if(curr == des){
                return true;
            }
            for(int i:adj.get(curr)){
                if(visited[i]==false){
                    q.add(i);
                    visited[i]=true;
                }
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=-0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        boolean[] visited = new boolean[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
         

        return BFS(adj, visited, source, destination);
    }
        
    
}