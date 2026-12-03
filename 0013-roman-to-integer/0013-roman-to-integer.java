class Solution {
    public int romanToInt(String s) {
        int num=0;
        for(int i=0;i<s.length();i++){
            int roman=value(s.charAt(i));
            if (i+1<s.length() && roman<value(s.charAt(i+1))){
                num-=roman;
            }
            else{
                num+=roman;
            }
        }
        return num;
    }

    public int value(char ch){
        if (ch=='V'){
            return 5;
        }
        if (ch=='I'){
            return 1;
        }
        if (ch=='L'){
            return 50;
        }
        if (ch=='C'){
         return 100;
        }
       if (ch=='D'){
            return 500;
       }
        if(ch=='M'){
            return 1000;
            }
            if(ch=='X'){
                return 10;
            }
            return 0;
    }
}
