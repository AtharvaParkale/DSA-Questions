class Solution {
    public String replaceDigits(String s) {
        if(s.length()==1) return s;

        StringBuilder sb = new StringBuilder(s);

        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)>=48 && sb.charAt(i)<=57){
                int total = sb.charAt(i-1) + (sb.charAt(i) - '0');
                char newChar = (char) total;

                sb.setCharAt(i, newChar); 

            }
        } 
        return sb.toString();  
    }
}