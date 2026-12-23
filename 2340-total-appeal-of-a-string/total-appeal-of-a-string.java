class Solution {
    public long appealSum(String s) {
        int[] last=new int[26];
        Arrays.fill(last,-1);
        long result=0l;
        long current=0l;

        for(int i=0;i<s.length();i++){
            int index=s.charAt(i)-'a';
            current+=i-last[index];
            result+=current;
            last[index]=i;
        }
        return result;
    }
}