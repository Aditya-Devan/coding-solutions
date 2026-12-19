class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
      int time=0;
        while(true){
            int ac=Math.min(4,numAdults);
            int cc=12-ac;
            if(cc>numChildren){
                return time;
            }
            numChildren-=cc;
            numAdults-=ac;
            time+=5;
        }
        
    }
}      