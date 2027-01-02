class Solution {
    public int secondHighest(String s) {
        char[] arr= s.toCharArray();
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int asci=(int)arr[i];
            if(asci>=48 && asci<=57){
                int digit=asci-48;
                if(digit>first){
                    second=first;
                    first=digit;

                }else if(digit>=second && digit!=first){
                    second=digit;
                }
            
        }
        }
        if(second==Integer.MIN_VALUE)
            return -1;
        return second;
    }
}