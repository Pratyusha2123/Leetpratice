import java.util.ArrayList;
import java.util.List;

public class TextJustification {

    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int n = words.length;
        int i = 0;

        while (i < n) {
            int j = i + 1;
            int lineLength = words[i].length();
            while (j < n && lineLength + 1 + words[j].length() <= maxWidth) {
                lineLength += 1 + words[j].length();
                j++;
            }

            int wordCount = j - i;
            int gaps = wordCount - 1;
            StringBuilder line = new StringBuilder(maxWidth);
            if (j == n || gaps == 0) {
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(' ');
                    }
                    line.append(words[k]);
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } else {
                int totalChars = 0;
                for (int k = i; k < j; k++) {
                    totalChars += words[k].length();
                }
                int totalSpaces = maxWidth - totalChars;
                int baseSpaces = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int spacesToAdd = baseSpaces + (extraSpaces > 0 ? 1 : 0);
                        if (extraSpaces > 0) {
                            extraSpaces--;
                        }
                        for (int s = 0; s < spacesToAdd; s++) {
                            line.append(' ');
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }

    public static void main(String[] args) {
        String[] words1 = {"This", "is", "an", "example", "of", "text", "justification."};
        for (String line : fullJustify(words1, 16)) {
            System.out.println("\"" + line + "\"");
        }

        System.out.println();

        String[] words2 = {"What", "must", "be", "acknowledgment", "shall", "be"};
        for (String line : fullJustify(words2, 16)) {
            System.out.println("\"" + line + "\"");
        }
    }
}
