// class Solution {
//     private Character shift(String c, int x){
//         int digit = Integer.parseInt(c);
//         digit += x;        
//         return (char)digit;
//     }
//     public String replaceDigits(String s) {
//         StringBuilder ans = new StringBuilder();
//         for(int i = 0; i<s.length(); i+=2){
//             char ch = s.charAt(i);
//             ans.append(ch);
//             ans.append(shift(ch, Integer.parseInt(s)));
//         }
//         return ans.toString();
//     }
// }
// wont work

class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            if(i%2==0){
                ans.append(s.charAt(i));
            }
            else{
                char shift = (char)(s.charAt(i-1) + (s.charAt(i) - '0'));
                ans.append(shift);
            }
        }
        return ans.toString();
    }
}
