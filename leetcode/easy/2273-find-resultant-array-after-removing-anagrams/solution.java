class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> ans=new ArrayList<>();
        char[] ch=words[0].toCharArray();
        Arrays.sort(ch);
                     String prev=new String(ch);

        ans.add(words[0]);
        for(int i=1;i<words.length;i++)
        {
            char[] c2=words[i].toCharArray();

             Arrays.sort(c2);
             String curr=new String(c2);
             if(!curr.equals(prev))
             {
                ans.add(words[i]);
                prev=curr;
             }

        }
        return ans;

        
    }
}