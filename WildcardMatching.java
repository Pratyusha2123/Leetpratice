public class WildcardMatching {

    public static boolean isMatch(String s, String p) {
        int sIdx = 0;
        int pIdx = 0;
        int matchIdx = 0;
        int starIdx = -1;

        while (sIdx < s.length()) {
            if (pIdx < p.length() && (p.charAt(pIdx) == '?' || p.charAt(pIdx) == s.charAt(sIdx))) {
                sIdx++;
                pIdx++;
            } else if (pIdx < p.length() && p.charAt(pIdx) == '*') {
                starIdx = pIdx;
                matchIdx = sIdx;
                pIdx++;
            } else if (starIdx != -1) {
                pIdx = starIdx + 1;
                matchIdx++;
                sIdx = matchIdx;
            } else {
                return false;
            }
        }

        while (pIdx < p.length() && p.charAt(pIdx) == '*') {
            pIdx++;
        }

        return pIdx == p.length();
    }

    public static void main(String[] args) {
        System.out.println(isMatch("aa", "a"));   
        System.out.println(isMatch("aa", "*"));  
        System.out.println(isMatch("cb", "?a"));   
        System.out.println(isMatch("adceb", "*a*b")); 
    }
}
