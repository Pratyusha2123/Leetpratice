import java.util.ArrayDeque;
import java.util.Deque;

public class SimplifyPath {

    public static String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        String[] parts = path.split("/");

        for (String part : parts) {
            if (part.isEmpty() || ".".equals(part)) {
                continue;
            }
            if ("..".equals(part)) {
                if (!stack.isEmpty()) {
                    stack.pollLast();
                }
            } else {
                stack.offerLast(part);
            }
        }

        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder simplified = new StringBuilder();
        while (!stack.isEmpty()) {
            simplified.append('/').append(stack.pollFirst());
        }

        return simplified.toString();
    }

    public static void main(String[] args) {
        System.out.println(simplifyPath("/home/"));                  
        System.out.println(simplifyPath("/home//foo/"));               
        System.out.println(simplifyPath("/home/user/Documents/../Pictures")); 
        System.out.println(simplifyPath("/../"));                      
        System.out.println(simplifyPath("/.../a/../b/c/../d/./"));    
    }
}
