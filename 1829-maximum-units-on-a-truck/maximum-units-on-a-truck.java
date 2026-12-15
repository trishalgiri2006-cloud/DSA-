class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
        int result = 0;
        for (int i = 0; i < boxTypes.length; i++) {
            if (truckSize - boxTypes[i][0] > 0) {
                result = result + (boxTypes[i][0] * boxTypes[i][1]);
                truckSize = truckSize - boxTypes[i][0];
            } else {
                result = result + (truckSize * boxTypes[i][1]);
                break;
            }
        }
        return result;
    }
}