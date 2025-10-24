class Solution {

public int value( char ch){
  if(ch == 'I')return  1;
  if(ch == 'V')return  5;
  if(ch == 'X')return  10;
  if(ch == 'L')return  50;
  if(ch == 'C')return  100;
  if(ch == 'D')return  500;
  return 1000;
}

    public int romanToInt(String s) {
        
        int n = s.length();
        int count =0;
        int discount=0;
        for(int i =0 ;i <n-1;i++){
            char ch = s.charAt(i);
            char sh = s.charAt(i+1);

            int st = value(sh);
            int c =value(ch);

            if(c < st){
                discount+=c;
            }
            else{
                count+=c;
            }
        }

            count+=value(s.charAt(n-1));
            return count - discount;
    }

}
