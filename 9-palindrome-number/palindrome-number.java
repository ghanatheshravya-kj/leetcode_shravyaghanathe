class Solution {
    public boolean isPalindrome(int x) {
        /*if (x < 0) {
            return false;
        }

        int original = x;
        int reverse = 0;

        while (x > 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x /= 10;
        }

        return original == reverse;*/
        String s=String.valueOf(x);
        int left=0;
        int right=s.length()-1;
        while(left<=right)
        {
            if(s.charAt(left)==s.charAt(right))
            {
                left++;
                right--;
            }
            else
            {
                return false;
            }
        }
        return true;
    }
}
