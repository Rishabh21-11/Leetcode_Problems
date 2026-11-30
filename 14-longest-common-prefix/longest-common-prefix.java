class Solution {
    public String longestCommonPrefix(String[] strs) {
        String result = "";
        if(strs == null || strs.length == 0){
            return result;
        }
        String first = strs[0];
        int firstlen = first.length();
        for(int i=1;i<strs.length;i++){
            String s = strs[i];
            while(firstlen > s.length() || !first.equals(s.substring(0,firstlen))){
                firstlen--;
                if(firstlen==0){
                    return "";
                }
                first = first.substring(0,firstlen);
            }
        }
        
        return first;
    }
}