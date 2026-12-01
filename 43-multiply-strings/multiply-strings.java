class Solution {
    public String multiply(String nums1, String nums2) {
        int m=nums1.length();
        int n=nums2.length();
        if (nums1.equals("0") || nums2.equals("0")) {
            return "0";
        }

        int[] arr=new int[m+n];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                int d1=nums1.charAt(i)-'0';
                int d2=nums2.charAt(j)-'0';
                int mult=d1*d2;
                int sum=mult+arr[i+j+1];
                // digit
                arr[i+j+1]=sum%10;
                // new carry must be added to carry
                arr[i+j]+=sum/10;

            }
        }
        StringBuilder sb = new StringBuilder();

        for (int digit : arr) {
            if (sb.length() == 0 && digit == 0) {
                continue;
            }

            sb.append(digit);
        }

        return sb.toString();
    }
}