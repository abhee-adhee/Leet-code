class Solution {
    public boolean checkStraightLine(int[][] coordinates) {

        int dx= coordinates[1][0] - coordinates[0][0];
        int dy = coordinates[1][1] - coordinates[0][1];
        for(int i = 1 ; i<coordinates.length;i++){
            int curx = coordinates[i][0] - coordinates[0][0];

            int cury = coordinates[i][1]-coordinates[0][1];
            if(dy*curx != dx*cury){
                return false;
            }

        }
        return true;
    }
}