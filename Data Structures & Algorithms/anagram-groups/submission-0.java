class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res  = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char ch[]= strs[i].toCharArray();
            Arrays.sort(ch);
            String sortedword = new String(ch);
            if(!map.containsKey(sortedword)){
                map.put(sortedword,new ArrayList<>());
            }
            map.get(sortedword).add(strs[i]);
        }
         for (List<String> group : map.values()) {
            res.add(group);
        }

        return res;
    }
}
