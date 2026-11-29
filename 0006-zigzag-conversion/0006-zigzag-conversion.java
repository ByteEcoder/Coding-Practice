class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1)
            return s;

        char[][] ch = new char[numRows][1000];
        String res = "";
        int t = 0;
        int j = 0;
        int i = 0;

        while (t < s.length()) {

            ch[i][j] = s.charAt(t);
            i++;
            t++;
            if(i==numRows-1)
            {
                while(i>0 && t<s.length())
                {
                    ch[i--][j++]=s.charAt(t++);
                }
            }
           

        }
        for (char[] row : ch) {
            StringBuilder temp = new StringBuilder();

            for (char c : row) {
                if (c != '\0')
                    temp.append(c);
            }

            res += temp.toString();
        }

        return res;
    }
}