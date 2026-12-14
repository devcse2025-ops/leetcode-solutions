class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list=new ArrayList<>();
        for(int i=left;i<=right;i++)
        {
            int num=i;
            int flag=0;
            while(num>0)
            {
                int d=num%10;
                if(d==0 || i%d!=0)
                {
                    flag=1;
                    break;
                }
                num=num/10;
            }
            if(flag==0)
            {
                list.add(i);
            }
        }
        return list;
    }
}