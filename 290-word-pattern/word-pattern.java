class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split("\\s+");
        if(pattern.length() != words.length){
            return false;
        }
        Map<Character, String> map = new HashMap<>();
        Map<String,Character> reversemap = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = words[i];
            if (map.containsKey(ch)) {
                String value = map.get(ch);
                if (!value.equals(word)) {
                    return false;
                }
            }
            if(reversemap.containsKey(word)){
                if(reversemap.get(word) != ch){
                    return false;
                }
            }
            map.put(ch,word);
            reversemap.put(word,ch);
        }
        return true;
    }
}