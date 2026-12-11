class Solution:
    def maxArea(self, height: list[int]) -> int:
        left=0
        right=len(height)-1
        maxarea=0
        while(left<right):
            minimum_height=min(height[left],height[right])
            width=right-left
            area=width*minimum_height
            if(height[left]<height[right]):
                left+=1
            else:
                right-=1
            maxarea=max(maxarea,area)
        return maxarea
        