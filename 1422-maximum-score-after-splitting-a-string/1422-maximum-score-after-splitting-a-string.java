class Solution {
    public int maxScore(String s) {
     int t1=0;
     for(int i=0;i<s.length();i++){
        if(s.charAt(i)=='1'){
            t1++;
        }
     }
   
      int c0=0;
      int c1=0;
      int max=0;
     for(int i=0;i<s.length()-1;i++){
          
        if(s.charAt(i)=='0'){
            c0++;
        }
        if(s.charAt(i)=='1'){
            c1++;
        }
        int sum=(t1-c1)+c0;
        if(max<sum){
            max=sum;
        }
     }
     return max;
    }
}