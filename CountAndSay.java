public class CountAndSay {

    public static String countAndSay(int n) {
        if (n <= 0) {
            return "";
        }

        String result = "1";
        for (int i = 1; i < n; i++) {
            StringBuilder next = new StringBuilder();
            int count = 1;

            for (int j = 1; j < result.length(); j++) {
                if (result.charAt(j) == result.charAt(j - 1)) {
                    count++;
                } else {
                    next.append(count).append(result.charAt(j - 1));
                    count = 1;
                }
            }
            next.append(count).append(result.charAt(result.length() - 1));
            result = next.toString();
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(countAndSay(1)); 
        System.out.println(countAndSay(4)); 
        System.out.println(countAndSay(5)); 
    }
}
