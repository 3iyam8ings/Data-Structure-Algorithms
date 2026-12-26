class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
      // off on off on off -> toggle
        boolean [] btn = new boolean[101];
        for(int bulb : bulbs){
            btn[bulb] = !btn[bulb] ;
        }
        List<Integer> ans = new ArrayList<>();
        for(int x=1;x<=100;x++) {
            if(btn[x]){
                ans.add(x);
            }
        } return ans; 
    }
}