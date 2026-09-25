class Solution { 
    public int trap(int[] height) { 
        
        int n = height.length;
        
        if (n == 0) return 0;
        
        int[] Tleft = new int[n]; 
        int[] Tright = new int[n]; 
        
        int water = 0; 
        
        Tleft[0] = height[0]; 
        
        for (int i = 1; i < n; i++) {
            Tleft[i] = Math.max(Tleft[i - 1], height[i]); 
        }
        
        Tright[n - 1] = height[n - 1]; 
        
        for (int i = n - 2; i >= 0; i--) {
            Tright[i] = Math.max(Tright[i + 1], height[i]); 
        }
        
        for (int i = 0; i < n; i++) {
            water += Math.min(Tleft[i], Tright[i]) - height[i];
        }
        
        return water; 
    } 
}
