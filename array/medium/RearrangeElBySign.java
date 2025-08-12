public class RearrangeElBySign {
     public static int[] rearrangeArray(int[] nums) {
        int ans[]= new int[nums.length];
        int even=0;
        int odd=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ans[even]=nums[i];
                even+=2;
            }else{
                ans[odd]=nums[i];
                odd+=2;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int nums[] = { 3, 1, -2, -5, 2, -4 };
        System.out.println("Rearranged array: ");
       int res[]= rearrangeArray(nums);
       for(int el : res){
           System.out.print(el + " ");
       }
    }
}
