public class uc7 {

    
    static class CharacterPatternMap {
        private char character;
        private String[] pattern;

        
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        
        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    
    public static String[] getPattern(char ch, CharacterPatternMap[] maps) {
        for (CharacterPatternMap map : maps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        return null;
    }

    
    public static void renderBanner(String word, CharacterPatternMap[] maps) {
        int height = 5;

        for (int row = 0; row < height; row++) {
            for (char ch : word.toCharArray()) {

                String[] pattern = getPattern(Character.toUpperCase(ch), maps);

                if (pattern != null) {
                    System.out.print(pattern[row] + "  ");
                } else {
                    System.out.print("?????  ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        
        CharacterPatternMap[] maps = {
                new CharacterPatternMap('O', new String[]{
                        " *** ",
                        "*   *",
                        "*   *",
                        "*   *",
                        " *** "
                }),

                new CharacterPatternMap('P', new String[]{
                        "**** ",
                        "*   *",
                        "**** ",
                        "*    ",
                        "*    "
                }),

                new CharacterPatternMap('S', new String[]{
                        " ****",
                        "*    ",
                        " *** ",
                        "    *",
                        "**** "
                })
        };

        
        renderBanner("OOPS", maps);
    }
}