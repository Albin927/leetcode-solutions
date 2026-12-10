class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        int stop = s.length()-1;
        while(start<stop){
            if(!Character.isLetterOrDigit(s.charAt(start))){
                start++;
                continue;
            }
            if(!Character.isLetterOrDigit(s.charAt(stop))){
                stop--;
                continue;
            }
            if(Character.toLowerCase(s.charAt(start))!=Character.toLowerCase(s.charAt(stop))){
                return false;
            }
            start++;
            stop--;

        }
        return true;
    }
}