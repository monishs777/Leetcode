class Solution {
    public int minDeletion(String s, int k) {
        int [] count= new int[26];
        for (char c : s.toCharArray()){
            count[c-'a']++;
        }
        Arrays.sort(count);
        return Arrays.stream(count,0,26-k).sum(); 
    }
}