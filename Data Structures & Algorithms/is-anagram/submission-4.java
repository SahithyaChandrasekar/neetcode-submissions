class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap <Character, Integer> tSet = new HashMap<>();
        HashMap <Character, Integer> sSet = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            sSet.put(s.charAt(i), sSet.getOrDefault(s.charAt(i), 0 )+ 1);
            tSet.put(t.charAt(i), tSet.getOrDefault(t.charAt(i), 0 )+ 1);
        }
        return sSet.equals(tSet);
    }
}
