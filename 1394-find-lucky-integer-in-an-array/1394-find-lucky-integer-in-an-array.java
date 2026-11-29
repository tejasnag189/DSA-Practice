class Solution {
    public int findLucky(int[] arr) {
        int max=Integer.MIN_VALUE;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int i=0;i<arr.length;i++){
        map.put(arr[i],map.getOrDefault(arr[i],0)+1);
       }
       for(int i=0;i<arr.length;i++){
        if(arr[i]==map.get(arr[i])){
            max=Math.max(arr[i],max);
        }
       }
    if(max==Integer.MIN_VALUE){
         return -1;
    }
    return max;
    }
}