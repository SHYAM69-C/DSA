class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n=bulbs.size();
       HashSet<Integer> bulbSet = new HashSet<>();
        for (int bulb : bulbs) {
            if (bulbSet.contains(bulb)) {
                bulbSet.remove(bulb);
                 } else {
                    bulbSet.add(bulb);
                       }
        }
        List<Integer> result = new ArrayList<>(bulbSet);
        result.sort(Integer::compareTo);
       
        return result;
    }
}