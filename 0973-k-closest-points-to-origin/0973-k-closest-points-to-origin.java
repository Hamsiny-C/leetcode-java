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
        int limit=0;
        for(int j=0;j<k;j++){
             limit=pq.poll();
        }
        int index=0;
         for(int i=0;i<points.length;i++){
            int x=points[i][0];
            int y=points[i][1];
            int d=(x*x)+(y*y);
              
               if(limit>=d && index<k){
                ans[index]=points[i];
                index=index+1;
               
               }
               }
        
        
        return ans;
    }
}