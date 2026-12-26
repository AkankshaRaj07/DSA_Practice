class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        for(int i =0; i<bulbs.size(); i++){
            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
            }
            else{
                set.remove(bulbs.get(i));
            }
        }
        for(int a: set){
            list.add(a);
        }
        Collections.sort(list);
        return list;
    }
}