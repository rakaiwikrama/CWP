package looping2;

public class WhileLoopNested {

    public String getTriangle(int max) {
        StringBuilder result = new StringBuilder();

        int i = 1;
        while (i <= max) {
            int j = 1;
            while (j <= i) {
                result.append("*");
                j++;
            }
            if (i < max) {
                result.append("\n");
            }
            i++;
        }

        return result.toString();
    }
}
