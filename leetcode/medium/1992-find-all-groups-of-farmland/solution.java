class Solution {
    public int[][] findFarmland(int[][] land) {
        
        List<int[]> ans = new ArrayList<>();
        for(int i=0;i<land.length;i++)
        {
            for(int j=0;j<land[0].length;j++)
            {
                if(land[i][j]==1)
                {
                    int r2 = i, c2 = j;
                    for(r2 = i; r2<land.length && land[r2][j]==1; r2++)
                    for(c2 = j; c2<land[0].length && land[r2][c2]==1;c2++)
                    land[r2][c2]=0;
                    ans.add(new int[]{i,j,r2-1,c2-1});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}