class Solution {
    public void reverseString(char[] s) {
        int start = 0;
        int stop = s.length-1;
        char temp = 'a';
        while(start<stop){
            temp = s[start];
            s[start] = s[stop];
            s[stop] = temp;
            start++;
            stop--;
        }
    }
}