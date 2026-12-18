class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];
        if(originalColor == color){
            return image;
        }
        dfs(image, sr, sc, originalColor, color);
        return image;
    }
    public void dfs(int[][] image, int r, int c, int originalColor, int color){
        int rows = image.length;
        int cols = image[0].length;
        //Boundary and color checking
        if(r<0 || c<0 || r >= rows || c >= cols ||  image[r][c] != originalColor){
            return;
        }
        //Change the current cell color
        image[r][c] = color;
        //Visit four directions
        dfs(image, r+1, c, originalColor, color);
        dfs(image, r-1, c, originalColor, color);
        dfs(image, r, c+1, originalColor, color);
        dfs(image, r, c-1, originalColor, color);
    }
}
