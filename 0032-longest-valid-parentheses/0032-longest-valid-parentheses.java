class Solution {
    public int longestValidParentheses(String s) {
        Stack<Integer> st=new Stack<>();
        int ans=0;
        int max=0;
        st.push(-1);
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        if(ch=='('){
            st.push(i);
        }
        else{
            if(!st.isEmpty()){
                st.pop();
            }
            if(st.isEmpty()){
                st.push(i);
            }
            else{
                ans=i-st.peek();
            }
            
        }
        max=Math.max(max,ans);
       }
      return max;
    }

}