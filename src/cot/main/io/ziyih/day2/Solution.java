package cot.main.io.ziyih.day2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Solution {
    public static Integer countDis(ArrayList<Character> pattern){
        Integer distance = 0;
        // 可以情况都包括但是这样太蠢了。012345. 
        // 如果letter相同，则distance=6
        // 如果r到任意其他字母，都是在一个组内，所以字母-r（0）
        // 如果是到排在自己前面的字母，比如说o（1）到r（0）则是6-1+0；b(4)到r（0）则是6-4+0； b到g（3），6-4+3
        // 公式就是6-现在的位置+要去的位置
        // roygbvroygbv
        
        // System.out.println(pattern);
        Iterator<Character> it = pattern.iterator();
        Integer now = 0;
        Integer next;
        while(it.hasNext()) {
            // System.out.println("distance: " + distance);
            next = convert(it.next());
            // System.out.println("now: " + now + " next: " + next);
            if (next > now) {
                distance = distance + (next - now);
            } else {
                distance = distance + (6 - now + next);
            }
            
            now = next;
        }

        return distance;
        
    }
    public static Integer convert(char letter){
        if (letter == 'r') {
            return 0;
        } else if (letter == 'o') {
            return 1;
        } else if (letter == 'y'){
            return 2;
        } else if (letter == 'g') {
            return 3;
        } else if (letter == 'b') {
            return 4;
        } else if (letter == 'v') {
            return 5;
        } else {
            throw new IllegalArgumentException(
                "Unvalid letter"
            );
        }
    }
    public static ArrayList<Character> arrange(ArrayList<Character> pattern) {
        ArrayList<Character> newPattern = new ArrayList<Character>();
        ArrayList<Character> order = new ArrayList<>(Arrays.asList('r', 'v', 'b', 'g', 'y', 'o'));
        Iterator<Character> orderIterator = order.iterator();
        while(orderIterator.hasNext()) {
            char letter = orderIterator.next();
            while(pattern.remove(Character.valueOf(letter))) {
                newPattern.add(letter);
            }
        }
        return newPattern;
    }
    
    public static void main(String[] args) {
        String str = "bobbvyororrybbyyyyvvbrobrborrbrybvbbryryrobbryvboyvyrbrbvbyryvvrrbrrybbryryyobrrvrvrbrbyoybbrryoroyvvyyyvyyyyyybyrrrbyvroryyybyyybbybyovyvyyryrrobryvryryyyrryrooyoborvyvrvryrrrryrbrrrybryvrrryryborvrvyvryobryrroroyrryoobvyborybryyoybryoybyrororbyorrbroybbrvybryyyoryryoyrroyorvryoyvyroorrrrobrvvrobvbryyobrobbryyybrrvybrrryryybovorrbryorbrorobbrbbyoybvooyvrvrbyobrrybyyoybrrvryvobborvbrbbybvryrbbrryyyorvoyorbrbyybbyrrbyobybvvobbbrorrbvvrrybbyobvvyvoybyyryorboyybrroorrbrrrbbyvbyrrbobybryvorryoyrrvrryrrrrbbvvryyrrvybbbyybbrbyyvoyyobryybvoyyyrbyvorryyrybvbbyyovyyyoovrobrbyooryybybbrbyryrbbrybyyvyyrrbrbbbbbybyrbroyyyobyrrrbvrbrrvvbboyrbyyrvbovrrrvryyrryybryyorrvyborbbyoyoyyyrvrryyybbyrvvorybryyvbobrbyyrrybybvobbyyryoyyybbyooryrovrrvbvvrovoybyvybyryyyvyrbyyyrobrbbyrybybboyyyrryovoyybrrrroyoyoybryybryrryrrborrrvvrbobrybrvrvvyyrrvobyryyyryborryyvybobryybvrbvvyyorrryvyybrobyyyryrbbrybrbbyrryybryrrvbroryyorrryyyoyvbovoybyvbryvbyvybbrbyrborrbbvryvorrbybbrvorbbyrrovrroybyrob";
        // String str = "roygbvroygbvroygbv";
        // System.out.println("final distance: " + countDis(str));
        ArrayList<Character> input = new ArrayList<Character>();
        for (char c : str.toCharArray()) {
            input.add(c);
        }

        ArrayList<Character> arranged = arrange(input);
        // System.out.println("new pattern: " + arranged);


        System.out.println("final distance: " + countDis(arranged));

    }
}