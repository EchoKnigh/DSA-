class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map= new HashMap<>();
        for( int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<arr.length;i++){
                if(map.get(arr[i])==1){
                    sb.append(arr[i]+",");
                }
            
        }
        String[] ans=sb.toString().split(",");

        for(int i=1;i<=ans.length;i++) {
            if (i==k) {
                return ans[i-1];
            }
        }
        return "";

    }
}