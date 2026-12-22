class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map= new HashMap<>();
        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if(map.size() <= k)
            return 0;

        ArrayList<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int deletions = 0;
        int remove = map.size() - k;

        for(int i=0;i<remove;i++){
            deletions+=freq.get(i);
        }
        return deletions;
    }
}