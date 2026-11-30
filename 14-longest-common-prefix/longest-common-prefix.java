class Solution {
    public String longestCommonPrefix(String[] strs) {
        String result = "";
        if(strs == null || strs.length == 0){
            return result;
        }
        for(int i=0;i<strs[0].length();i++){
            boolean isEqual = true;
            for(int j=1;j<strs.length;j++){
                
                if(i >= strs[j].length() || strs[0].charAt(i)!=strs[j].charAt(i)){
                    isEqual = false;
                    break;
                }
            }
            if(isEqual){
                result = result + strs[0].charAt(i);
            }else{
                break;
            }
        }
        return result;
    }
}