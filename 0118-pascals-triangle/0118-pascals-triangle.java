class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i<numRows; i++){
            ans.add(new ArrayList<>());
        }
        // ans.add(new ArrayList<>());
        ans.get(0).add(1);
        if (numRows == 1){             
             return ans;
        }

        for(int i = 1; i< numRows; i++){
            List<Integer> tmp = new ArrayList<>();
            int sum = 0;
            int size = ans.get(i-1).size();
            for(int j =0 ; j<size; j++){
                int val = ans.get(i-1).get(j);
                sum += val;
                tmp.add(sum);
                sum = val;
            } 
            tmp.add(1);

            // error got from this 
            // ans.add(tmp);
           ans.set(i, tmp); 
           // this is because i already above created empty list
        }
        return ans;
    }
}