class Solution {
    public boolean wordPattern(String pattern, String s) {
        char[] ch=pattern.toCharArray();
        String[] str=s.split(" ");
        HashMap<Character,String> map=new HashMap<>();
        if(ch.length!=str.length){
            return false;
        }
        for(int i=0;i<ch.length;i++){
            if(map.containsKey(ch[i])){
                String st=map.get(ch[i]);
                if(!st.equals(str[i])){
                  return false;
                }
            }
            else{
                if(map.containsValue(str[i])){
                    return false;
                }
                map.put(ch[i],str[i]);
            }
        }
        return true;
    }
}