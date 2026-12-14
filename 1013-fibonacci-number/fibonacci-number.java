class Solution {
    public int fib(int n) {
        if(n==1){
            return 1;
        }
        int first = 0;
        int second = 1;
        int temp = 0;
        int count = 1;
        while(count < n){
            temp = first+second;
            first = second;
            second = temp;
            count++;
        }
        return temp;

    }
}