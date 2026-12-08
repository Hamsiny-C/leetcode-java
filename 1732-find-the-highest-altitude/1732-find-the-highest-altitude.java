class Solution {
    public int largestAltitude(int[] gain) {
        int max= 0;
        int currentAltitude = 0;
        for(int i=1;i<gain.length;i++){
            gain[i]+=gain[i-1];
            
        }
        for(int i=0;i<gain.length;i++){
            if(gain[i]>max){
                max=gain[i];
            }
        }
        
        return max;
    }
}