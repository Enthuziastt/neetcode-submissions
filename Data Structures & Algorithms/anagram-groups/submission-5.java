//import java.util.*;

public class Solution {
//    public static void main(String[] args) {
//        Solution sol = new Solution();
//        String[] strs = {"", "b"};
//        List<List<String>> result = sol.groupAnagrams(strs);
//        System.out.println(result);
////
//    }

    public List<List<String>> groupAnagrams(String[] strs) {

        // so the algorithm is simple, we have at max 10 to the power 6 comparisons,
        // and for each of the comparison, we have 26 more comparisons. so we are going to first store the
        // frequency of each element in each word, later compare using hashmaps simple

        //        even for implementation, i ll have to keep a super list in the beginning,
        //        while going through an element, try to mark it 0 or 1 that tells us if that
        //        element is caught or not and skip it or otherwise, we will create duplicates
        //        in multiple buckets


        List<List<String>> parentList = new ArrayList<>();


        List<Integer> alreadyAdded = new ArrayList<>(Collections.nCopies(strs.length, 0));
        for (int i = 0; i < strs.length; i++) {

//            Map<Character, Integer> testMap = new HashMap<>();
//            //            i want to create the parent map here
//            String testString = strs[i];
//            for (Character ch : testString.toCharArray()) {
//                testMap.put(ch, testMap.getOrDefault(ch, 0) + 1);
//            }
//            System.out.println(testMap);


            if (alreadyAdded.get(i).equals(0)) {

//                so if it is a new bucket


                //            then you want to create a bucket and place that in the superList
                List<String> childList = new ArrayList<>();
                childList.add(strs[i]);


                Map<String, Integer> parentMap = new HashMap<>();
                //            i want to create the parent map here
                String parentString = strs[i];
                for (Character ch : parentString.toCharArray()) {
                    parentMap.put(String.valueOf(ch), parentMap.getOrDefault(String.valueOf(ch), 0) + 1);
                }
                parentMap.put("", parentMap.getOrDefault("", 0) + 1);

//                System.out.println(parentMap);

                for (int j = i + 1; j < strs.length; j++) {
                    if (alreadyAdded.get(j).equals(0)) {
                        Map<String, Integer> childMap = new HashMap<>();
                        //            i want to create the parent map here
                        String childString = strs[j];
                        for (Character ch : childString.toCharArray()) {
                            childMap.put(String.valueOf(ch), childMap.getOrDefault(String.valueOf(ch), 0) + 1);
                        }
                        childMap.put("", childMap.getOrDefault("", 0) + 1);

//                        System.out.println(childMap);


                        //            here we want to compare the parent with the child map and put them in a bucket if
                        //            needed


//                        boolean flag = true;
//                        for (Map.Entry<String, Integer> entry : parentMap.entrySet()) {
//                            if (!childMap.containsKey(entry.getKey()) ||
//                                    !(parentMap.get(entry.getKey()).equals(childMap.get(entry.getKey())))) {
//                                flag = false;
//                            }
//                        }
//                        //                        i need to add here a condition that the character array cannot be
//                        //                        empty
                        if (parentMap.equals(childMap)) {
                            alreadyAdded.set(j, 1);
                            childList.add(strs[j]);
                        }
                    }
                }
                parentList.add(childList);
            }

        }
        return parentList;
    }
}
