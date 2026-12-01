package cot.main.io.ziyih.day1;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Solution {
    public static Map<Integer, Integer> getMap(String filePath) {
        LinkedHashMap<Integer, Integer> idMap = new LinkedHashMap<>();

        File input = new File(filePath);

        try (Scanner myReader = new Scanner(input)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                Integer id = Integer.parseInt(data);
                Integer value = idMap.get(id);
                if (value == null) {
                    idMap.put(id, 1);
                } else {
                    idMap.put(id, value + 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occured.");
            e.printStackTrace();
        }
        // return idMap.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).limit(3).collect(Collectors.toMap(
        //   Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
        return idMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).limit(3).collect(Collectors.toMap(
          Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
    }
    public static void main(String[] args) {
        Map<Integer, Integer> result = getMap("input.txt");
        System.out.println(result.keySet().stream().reduce(1, (a,b)->a*b));
    }
}