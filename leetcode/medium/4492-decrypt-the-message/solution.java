class Solution {
    public String decryptMessage(String s) {
        String[] tokens = s.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < tokens.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(decryptToken(tokens[i]));
        }

        return result.toString();
    }

    private String decryptToken(String token) {
        int hashIdx = token.indexOf('#');
        String word = token.substring(0, hashIdx);
        int key = Integer.parseInt(token.substring(hashIdx + 1));
        int shift = key % 26;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            char shifted = (char) ('a' + (c - 'a' - shift + 26) % 26);
            sb.append(shifted);
        }

        return sb.toString();
    }
}