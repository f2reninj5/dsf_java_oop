import java.util.*;
import java.util.function.Supplier;

class Crypt {
    public static char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();

    public static boolean isPalindrome(String s) {
        // check if the string is the same backwards
        return false;
    }

    public static Map<Character, Character> createAlphabetMap(String a) {
        // map each character in the alphabet to a new character at the same position in String a
        //
        // example:
        //
        // String a = "rstabcxyzlmndefvghijkopuqw"
        //
        // a -> r
        // b -> s
        // c -> t
        // ...

        return null;
    }

    public static String mapCharacters(String s, Map<Character, Character> map) {
        // map each character in the string to a new character using the map

        return null;
    }

    public static String unscramble() {
        String s = "vfj uzyj fxc pjjw nzkrgwi tjkl fxkc xyy vfj uzkwgwi, qbkgwi-dyjxwgwi fgq ygvvyj fzuj. hgkqv ngvf pkzzuq, vfjw ngvf cmqvjkq; vfjw zw yxccjkq xwc qvjbq xwc dfxgkq, ngvf x pkmqf xwc x bxgy zh nfgvjnxqf; vgyy fj fxc cmqv gw fgq vfkzxv xwc jljq, xwc qbyxqfjq zh nfgvjnxqf xyy ztjk fgq pyxdr hmk, xwc xw xdfgwi pxdr xwc njxkl xkuq. qbkgwi nxq uztgwi gw vfj xgk xpztj xwc gw vfj jxkvf pjyzn xwc xkzmwc fgu, bjwjvkxvgwi jtjw fgq cxkr xwc yznyl ygvvyj fzmqj ngvf gvq qbgkgv zh cgtgwj cgqdzwvjwv xwc yzwigwi. gv nxq quxyy nzwcjk, vfjw, vfxv fj qmccjwyl hymwi cznw fgq pkmqf zw vfj hyzzk, qxgc 'pzvfjk!' xwc 'z pyzn!' xwc xyqz 'fxwi qbkgwi-dyjxwgwi!' xwc pzyvjc zmv zh vfj fzmqj ngvfzmv jtjw nxgvgwi vz bmv zw fgq dzxv. qzujvfgwi mb xpztj nxq dxyygwi fgu gubjkgzmqyl, xwc fj uxcj hzk vfj qvjjb ygvvyj vmwwjy nfgdf xwqnjkjc gw fgq dxqj vz vfj ixtjyjc dxkkgxij-ckgtj znwjc pl xwguxyq nfzqj kjqgcjwdjq xkj wjxkjk vz vfj qmw xwc xgk. qz fj qdkxbjc xwc qdkxvdfjc xwc qdkxppyjc xwc qdkzzijc xwc vfjw fj qdkzzijc xixgw xwc qdkxppyjc xwc qdkxvdfjc xwc qdkxbjc, nzkrgwi pmqgyl ngvf fgq ygvvyj bxnq xwc umvvjkgwi vz fguqjyh, 'mb nj iz! mb nj iz!' vgyy xv yxqv, bzb! fgq qwzmv dxuj zmv gwvz vfj qmwygifv, xwc fj hzmwc fguqjyh kzyygwi gw vfj nxku ikxqq zh x ikjxv ujxczn. 'vfgq gq hgwj!' fj qxgc vz fguqjyh. 'vfgq gq pjvvjk vfxw nfgvjnxqfgwi!' vfj qmwqfgwj qvkmdr fzv zw fgq hmk, qzhv pkjjojq dxkjqqjc fgq fjxvjc pkzn, xwc xhvjk vfj qjdymqgzw zh vfj djyyxkxij fj fxc ygtjc gw qz yzwi vfj dxkzy zh fxbbl pgkcq hjyy zw fgq cmyyjc fjxkgwi xyuzqv ygrj x qfzmv. emubgwi zhh xyy fgq hzmk yjiq xv zwdj, gw vfj ezl zh ygtgwi xwc vfj cjygifv zh qbkgwi ngvfzmv gvq dyjxwgwi, fj bmkqmjc fgq nxl xdkzqq vfj ujxczn vgyy fj kjxdfjc vfj fjcij zw vfj hmkvfjk qgcj.";

        // use your mapping functions to unscramble this text!

        System.out.println(s);

        return s;
    }
}

/*
 *
 *
 *
 * tests
 *
 *
 *
 */

class Task3 {
    private static class Test {
        public static boolean isPalindrome1() {
            return Crypt.isPalindrome("i");
        }

        public static boolean isPalindrome2() {
            return Crypt.isPalindrome("anna");
        }

        public static boolean isPalindrome3() {
            return Crypt.isPalindrome("step on no pets");
        }

        public static boolean isPalindrome4() {
            return !Crypt.isPalindrome("abca");
        }

        public static boolean createAlphabetMap1() {
            Map<Character, Character> map = Crypt.createAlphabetMap("rstabcxyzlmndefvghijkopuqw");
            return map.get('a') == 'r' && map.get('b') == 's' && map.get('c') == 't' && map.get('d') == 'a' &&
                    map.get('e') == 'b' && map.get('f') == 'c' && map.get('g') == 'x' && map.get('h') == 'y' &&
                    map.get('i') == 'z' && map.get('j') == 'l' && map.get('k') == 'm' && map.get('l') == 'n' &&
                    map.get('m') == 'd' && map.get('n') == 'e' && map.get('o') == 'f' && map.get('p') == 'v' &&
                    map.get('q') == 'g' && map.get('r') == 'h' && map.get('s') == 'i' && map.get('t') == 'j' &&
                    map.get('u') == 'k' && map.get('v') == 'o' && map.get('w') == 'p' && map.get('x') == 'u' &&
                    map.get('y') == 'q' && map.get('z') == 'w';
        }

        public static boolean mapCharacters1() {
            Map<Character, Character> map = Crypt.createAlphabetMap("rstabcxyzlmndefvghijkopuqw");
            return Crypt.mapCharacters("the quick brown fox jumps over the lazy dog", map).equals("jyb gkztm shfpe cfu lkdvi fobh jyb nrwq afx");
        }

        public static boolean unscramble() {
            String answer = "the mole had been working very hard all the morning, spring-cleaning his little home. first with rooms, then with dusters; then on ladders and steps and chairs, with a brush and a pail of whitewash; till he had dust in his throat and eyes, and splashes of whitewash all over his black fur, and an aching back and weary arms. spring was moving in the air above and in the earth below and around him, penetrating even his dark and lowly little house with its spirit of divine discontent and longing. it was small wonder, then, that he suddenly flung down his brush on the floor, said 'bother!' and 'o blow!' and also 'hang spring-cleaning!' and bolted out of the house without even waiting to put on his coat. something up above was calling him imperiously, and he made for the steep little tunnel which answered in his case to the gavelled carriage-drive owned by animals whose residences are nearer to the sun and air. so he scraped and scratched and scrabbled and scrooged and then he scrooged again and scrabbled and scratched and scraped, working busily with his little paws and muttering to himself, 'up we go! up we go!' till at last, pop! his snout came out into the sunlight, and he found himself rolling in the warm grass of a great meadow. 'this is fine!' he said to himself.  'this is better than whitewashing!' the sunshine struck hot on his fur, soft breezes caressed his heated brow, and after the seclusion of the cellarage he had lived in so long the carol of happy birds fell on his dulled hearing almost like a shout.  jumping off all his four legs at once, in the joy of living and the delight of spring without its cleaning, he pursued his way across the meadow till he reached the hedge on the further side.";
            return Crypt.unscramble().equals(answer);
        }
    }

    public static void main(String[] args) {
        LinkedHashMap<String, Supplier<Boolean>> tests = new LinkedHashMap<>();
        tests.put("isPalindrome1", Test::isPalindrome1);
        tests.put("isPalindrome2", Test::isPalindrome2);
        tests.put("isPalindrome3", Test::isPalindrome3);
        tests.put("isPalindrome4", Test::isPalindrome4);
        tests.put("createAlphabetMap1", Test::createAlphabetMap1);
        tests.put("mapCharacters1", Test::mapCharacters1);
        tests.put("unscramble", Test::unscramble);

        for (String testName : tests.keySet()) {
            Supplier<Boolean> test = tests.get(testName);
            boolean passed = false;

            try {
                passed = test.get();
            } catch (Exception e) {
                e.printStackTrace(System.err);
            }

            if (passed) {
                System.out.println("✅ " + testName + "\n");
            } else {
                System.err.println("❌ " + testName + "\n");
            }
        }

        Crypt.unscramble();
    }
}
