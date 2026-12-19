class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; ++i) {
            String str = words[i];
            sb.append(str);

            if (sb.toString().equals(s)) {
                return true;
            }
        }

        return false;
    }
}