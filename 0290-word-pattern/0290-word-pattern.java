class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> map=new HashMap<>();
        String[] str=s.split(" ");
        int i=0;
        if(pattern.length() != str.length)
            return false;
        while(i<pattern.length())
        {
           if(map.containsKey(pattern.charAt(i)))
           {
            if(!map.get(pattern.charAt(i)).equals(str[i]))
                return false;
           }
            else 
            {
                if(map.containsValue(str[i]))
                    return false;
                
                map.put(pattern.charAt(i), str[i]);
            }
           
           i++;

        }
        return true;
    }
}