import java.util.HashMap;

public class uc8 {

    
    public static void renderBanner(String word, HashMap<Character, String[]> map) {
        int height = 5;

        for (int row = 0; row < height; row++) {
            for (char ch : word.toCharArray()) {

                String[] pattern = map.get(Character.toUpperCase(ch));

                if (pattern != null) {
                    System.out.print(pattern[row] + "  ");
                } else {
                    System.out.print("?????  "); // fallback
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        
        HashMap<Character, String[]> patternMap = new HashMap<>();

        

        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });

        
        String word = "OOPS";
        renderBanner(word, patternMap);
    }
}