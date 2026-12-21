class Solution {
    public int lengthOfLongestSubstring(String s) {
       int max=0;
       for(int j=0;j<s.length();j++){
        HashSet<Character> set =new HashSet<>();
        for(int i=j;i<s.length();i++){
        char ch=s.charAt(i);
        if(set.contains(ch)){
            break;
        }
        set.add(ch);
        max=Math.max(max,i-j+1);
       } 
       
    }
return max;
}
}