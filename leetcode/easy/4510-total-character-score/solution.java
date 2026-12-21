class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:word.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int n=limits.length;
        int score=0;
        for(int i=0;i<n;i++){
            int occNum=limits[i];
            char ch=chars.charAt(i);
            if(map.containsKey(ch)){
                score+=Math.min(occNum,map.get(ch));
            }
        }

        return score;
        
    }
}