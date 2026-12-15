class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int product = 1;
        int x = n;

        while(x > 0){
            int a = x % 10;
            sum += a;
            product *= a;
            x = x/10;
        }

        return product - sum;
        
    }
}