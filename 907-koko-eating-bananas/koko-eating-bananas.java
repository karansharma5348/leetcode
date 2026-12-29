class Solution {

    public int findMax(int[] piles) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < piles.length; i++) {
            max = Math.max(max, piles[i]);
        }

        return max;
    }

    public long calculateTotalHours(int[] piles, int hourly) {
        long totalHours = 0;

        for (int pile : piles) {
            totalHours = totalHours+(pile/hourly);
            if(pile % hourly != 0){
                totalHours++;
            }
        }

        return totalHours;
    }

    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = findMax(piles);

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long totalHours = calculateTotalHours(piles, mid);

            if (totalHours <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}