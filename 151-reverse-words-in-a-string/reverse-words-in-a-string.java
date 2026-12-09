class Solution {
    //O(n) time and O(n) space
    public String reverseWords(String s) {
        String[] strArr=s.split("\\s+");
        StringBuilder sb=new StringBuilder();
        for(int i=strArr.length-1;i>=1;i--){
            sb.append(strArr[i]);
            sb.append(" ");
        }
        sb.append(strArr[0]);
        return sb.toString().trim();
        
    }
}