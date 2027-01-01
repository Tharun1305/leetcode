class Solution(object):
    def countSymmetricIntegers(self, low, high):
        count=0
        for i in range(low,high+1):
            s=str(i)
            if len(s)%2==1:
                continue
            if sum(map(int,s[len(s)//2:]))==sum(map(int,s[0:len(s)//2])):
                count+=1
        return count
        