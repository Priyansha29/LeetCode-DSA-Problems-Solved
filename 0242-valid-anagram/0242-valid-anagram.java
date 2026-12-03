class Solution {
    public boolean isAnagram(String s, String t) {
        s=s.replaceAll("\\s","").toLowerCase();
        t=t.replaceAll("\\s","").toLowerCase();
        // if lengths don't match
        if (s.length() != t.length()){
            return false;
        }
        // convert strs to c arrays and sort em
        char[] charArray1=s.toCharArray();
        char[] charArray2=t.toCharArray();
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        //compare sorted arrays
        return Arrays.equals(charArray1, charArray2);
    }
}