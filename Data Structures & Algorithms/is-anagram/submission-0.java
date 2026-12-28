class Solution {
    public boolean isAnagram(String s, String t) {
        int n1=s.length();
        int n2 = t.length();
        if(n1!=n2){
            return false;
        }
        TreeMap<Character,Integer> map1 = new TreeMap<>();
        TreeMap<Character,Integer> map2 = new TreeMap<>();
        for(int i = 0;i<n1;i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);
            if(!map1.containsKey(ch1)){
                map1.put(ch1,1);
            }
            else{
                map1.put(ch1,map1.get(ch1)+1);
            }
            if(!map2.containsKey(ch2)){
                map2.put(ch2,1);
            }
            else{
                map2.put(ch2,map2.get(ch2)+1);
            }
        }
        return map1.equals(map2);

    }
}
