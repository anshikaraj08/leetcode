class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> forward=new HashMap<>();
        HashMap<Character,Character> reverse=new HashMap<>();
        int n=s.length();
        int m=t.length();
        if(n!=m) return false;

        for(int i=0;i<n;++i){
            char src=s.charAt(i);
            char tar=t.charAt(i);

            if(forward.containsKey(src) && forward.get(src)!=tar){
                return false;
            }
            if(reverse.containsKey(tar) && reverse.get(tar)!=src){
                return false;
            }

            forward.put(src,tar);
            reverse.put(tar,src);

        }
        return true;
        


    }
}