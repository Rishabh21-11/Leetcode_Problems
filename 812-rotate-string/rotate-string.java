class Solution {
    public boolean rotateString(String s, String goal) {
        char[] ch = s.toCharArray();
        char[] ch1 = goal.toCharArray();
        
        if(s.length() != goal.length()){
            return false;
        }
        if(Arrays.equals(ch, ch1)){
            return true;
        }
        for(int i=0;i<ch.length;i++){
            int temp = ch[ch.length-1];
            for(int j=ch.length-1;j>0;j--){
                ch[j] = ch[j-1];
            }
            ch[0] = (char)temp;
            if(Arrays.equals(ch,ch1)){
                return true;
            }
        }
        return false;
        }
}