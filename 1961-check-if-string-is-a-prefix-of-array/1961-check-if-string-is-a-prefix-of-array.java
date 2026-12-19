class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        StringBuilder st=new StringBuilder();
        int i=0;
        int n2=words.length;
        while(st.length()<n && i<n2)
        {
            st.append(words[i]);
            i++;
        }

        if(st.length()==n && s.equals(st.toString()))
        {
            return true;
        }
        return false;
    }
}