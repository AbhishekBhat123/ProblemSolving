// class Solution {
//     public int hammingDistance(int x, int y) {
//         int cnt = 0;
//         int val = 0;
//         val = (x ^ y);

//         while(val > 0){
//             if((val & 1) == 1){
//                 cnt++;
//             }
//             val = val >> 1;
//         }
//         return cnt;
//     }
// }
// above works


class Solution {
    public int hammingDistance(int x, int y) {
        int cnt = 0;
        int val = 0;
        val = (x ^ y);

        while(val != 0){
            val = val & (val - 1);
            cnt++;
        }
        return cnt;
    }
}