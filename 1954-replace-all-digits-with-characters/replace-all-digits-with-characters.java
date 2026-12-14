class Solution {
    public String replaceDigits(String s) {
    //    char[] arr = s.toCharArray();
    //     StringBuilder sb = new StringBuilder();
    //     for(int i = 0; i < arr.length; i++) {
    //         if(Character.isDigit(arr[i])) {
    //             int shift = arr[i] - '0';
    //             sb.append((char)(arr[i - 1] + shift));
    //         } else {
    //             sb.append(arr[i]);
    //         }
    //     }

    //     return sb.toString();

        char[]arr=s.toCharArray();
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<arr.length;i++){
            if(Character.isDigit(arr[i])){
                int shift=arr[i]-'0';
                sb.append((char)(arr[i-1]+shift));

            }else{
                sb.append(arr[i]);
            }
        }
        return sb.toString();
    }
}