class Solution {
    public boolean detectCapitalUse(String word) {
            int cap = 0;
        int nocap = 0;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                nocap++;
            } else if (ch >= 'A' && ch <= 'Z') {
                cap++;
            }

            if (cap != 0 && nocap != 0) {
                if (cap != 1 || i != 0 && word.charAt(0) >= 'a' && word.charAt(0) <= 'z')
                    return false;
            }
        }

        return true;
    }
}