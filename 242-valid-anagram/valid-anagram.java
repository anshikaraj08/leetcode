class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        // small optimization
        if(n!=m) return false;
        int []freq=new int[26];
        
        for(int i=0;i<n;++i){
            char c=s.charAt(i);
            int idx=c-'a'; //c->implicit conversion to ascii int and same with 'a' 
            // idx = 100 - 97 = 3

            freq[idx]++;
            char c2=t.charAt(i);
            int idx2=c2-'a'; //c->implicit conversion to ascii int and same with 'a' 
            freq[idx2]--;
        }
        // for(int i=0;i<m;++i){
        //     char c=t.charAt(i);
        //     int idx=c-'a'; //c->implicit conversion to ascii int and same with 'a' 
        //     freq[idx]--;
        // }
        for (int i = 0; i < 26; ++i) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;

    }
}