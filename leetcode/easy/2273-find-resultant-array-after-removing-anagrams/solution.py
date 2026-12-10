class Solution:
    def removeAnagrams(self, words: list[str]) -> list[str]:
        
    

        ans= []

        ch = ''.join(sorted(( words[0])))
        prev=ch

       
        ans.append(words[0])

        for i in range(1,len(words)):
        
            c2 =''.join(sorted(words[i]))

           

            curr = c2

            if curr!=prev:

            
                ans.append(words[i])
                prev = curr
            
        

        return ans
    

        