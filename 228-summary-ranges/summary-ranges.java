class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> list = new ArrayList<>();
        String arrow = "->";
        int len = nums.length;
            for(int i=0;i<len;i++){
                int start = nums[i];
                while(i+1<len && nums[i+1]-nums[i] == 1){
                    i++;
                }
                if(start != nums[i]){
                    String str = start + arrow + nums[i];
                    list.add(str);
                }else{
                    list.add(start+"");
                }
            }
            
        return list;
    }
}