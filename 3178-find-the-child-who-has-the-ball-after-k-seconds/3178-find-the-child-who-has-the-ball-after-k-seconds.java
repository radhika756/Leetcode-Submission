class Solution {
    public int numberOfChild(int n, int k) {
        int pos=0;
        int d=1;
        for(int i=0;i<k;i++){
           
            if(d==1)pos++;
            else pos--;
             if(pos==n-1 || pos==0){
                d*=-1;
            }
        }
        return pos;
    }
}