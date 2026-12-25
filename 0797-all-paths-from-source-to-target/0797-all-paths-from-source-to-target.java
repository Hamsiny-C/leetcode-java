class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> res=new ArrayList<>();
        Queue<List<Integer>> q=new LinkedList<>();
        q.add(new ArrayList<>(Arrays.asList(0)));
        int target=graph.length-1;
        while(!q.isEmpty()){
            List<Integer> path=q.poll();
            int node=path.get(path.size()-1);
            if(node==target){
                res.add(path);
                continue;
            }
            for(int nei:graph[node]){
                List<Integer> newPath=new ArrayList<>(path);
                newPath.add(nei);
                q.add(newPath);
            }
        }
    return res;
    }
}