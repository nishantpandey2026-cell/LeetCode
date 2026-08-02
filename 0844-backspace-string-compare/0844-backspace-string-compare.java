class Solution {
    public boolean backspaceCompare(String s, String t) {
       StringBuilder ac=new StringBuilder();
       StringBuilder ac1=new StringBuilder();
       int count=0;
       for(int i=s.length()-1;i>=0;i--)
       {
           if(s.charAt(i)=='#')
           {
              count+=1;
              continue;
           }

           if(count>0)
           {
              count-=1;
           }
           else
           {
              ac.insert(0,s.charAt(i));
           }
       }
       count=0;
       for(int i=t.length()-1;i>-1;i--)
       {
           if(t.charAt(i)=='#')
           {
              count+=1;
              continue;
           }

           if(count>0)
           {
              count-=1;
           }
           else
           {
              ac1.insert(0,t.charAt(i));
           }
       }
        return ac.toString().equals(ac1.toString());
    }
}
