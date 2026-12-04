class Solution {
    public int firstMatchingIndex(String s) {
        int left=0;
        int right=s.length()-1;
        if(s.length()%2==0){
        while(left<right){
            if(s.charAt(left)==s.charAt(right)){
                return left;
            }
            left++;
            right--;
            }
        }else{
            while(left<right){
            if(s.charAt(left)==s.charAt(right)){
                return left;
            }
            left++;
            right--;
            }
            return (s.length()-1)/2;
        }
        return -1;
    }
}