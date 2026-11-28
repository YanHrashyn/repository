// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/description/

class Solution {
    public char kthCharacter(int k) {
        String s = "a";
        while(s.length() < k){
            int n = s.length();
            for(int i = 0; i <n; i++){
                char ch = (char) (s.charAt(i) + 1);
                s += ch;
            }
        }
        return s.charAt(k-1);
    }
}
