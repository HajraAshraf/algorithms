//template for DFS

public class DFS{
    public static void dfs(List<List<Integer>> grid, int node, boolean[] visited){
       visited[node]=true;
       for(Integer nei:grid.get(node)){
        if(!visited[node])
        dfs(grid,nei,visited);
       }
    }
}
