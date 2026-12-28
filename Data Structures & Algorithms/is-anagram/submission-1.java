class Solution {
    public boolean isAnagram(String s, String t) {
       int n1 = s.length();
       int n2 = t.length();
       if(n1!=n2){
        return false;
       }
       char[] ch1 = s.toCharArray();
       Arrays.sort(ch1);
       s = new String(ch1);
       char[] ch2 = t.toCharArray();
       Arrays.sort(ch2);
       t = new String(ch2);
       return s.equals(t);
    }
}
