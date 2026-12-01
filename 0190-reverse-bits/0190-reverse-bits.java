// class Solution {
//     public int reverseBits(int n) {
//        int val  = 0;
//        while(n>0){
//           val |= n&1;
//           n = n>>1;
//           val = val<<1; 
//        } 
//        return val;
//     }
// }
// wont works

class Solution {
    public int reverseBits(int n) {
        int val = 0;
       for(int i = 0; i<32; i++){
          val = val<<1;
          val |= (n & 1);
          n = n>>>1;
       }
       return val;
    }
}