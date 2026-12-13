class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int sqt=0;
        for(int i=0;i<points.length;i++){
            int x=points[i][0];
            int y=points[i][1];
            int d=(x*x)+(y*y);
            pq.add(d);
        }
        int[][] ans=new int[k][2];
        boolean[] visited=new boolean[points.length];
        for(int j=0;j<k;j++){
            int min=pq.poll();
         for(int i=0;i<points.length;i++){
            int x=points[i][0];
            int y=points[i][1];
            int d=(x*x)+(y*y);
               if(!visited[i]){
               if(min==d){
                ans[j]=points[i];
                visited[i]=true;
                break;
               }
               }
            }
        }
        return ans;
    }
}