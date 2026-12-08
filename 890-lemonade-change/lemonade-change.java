class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;

        for (int i = 0; i < bills.length; i++) {
            if (bills[i] == 5)
                five++;
            else if (bills[i] == 10)
                ten++;

            int balance = bills[i] - 5;

            while (balance > 0) {
                if (balance >= 10 && ten > 0) {
                    ten--;
                    balance -= 10;
                }
                else if (five > 0) {
                    five--;
                    balance -= 5;
                }
                else {
                    return false;
                }
            }
        }

        return true;
    }
}