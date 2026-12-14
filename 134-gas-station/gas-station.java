class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int car = 0;
        int start = 0;
        int i = 0;
        int size = gas.length;
        while (i < size) {
            car += gas[i] - cost[i];
            if (car < 0) {
                start = i + 1;
                car = 0;
            }
            i++;
        }
        if (start == size)
            return -1;

        i = start;
        car = 0;
        do {
            car += gas[i];

            if (car < cost[i])
                return -1;

            car -= cost[i];
            i = (i + 1) % size;

        } while (i != start);

        return start;
    }
}