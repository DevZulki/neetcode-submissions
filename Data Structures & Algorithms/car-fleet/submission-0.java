

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        // sort by position, closest to the target first
        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        int fleets = 0;
        double lastTime = 0; // arrival time of the fleet just ahead

        for (int[] car : cars) {
            double time = (double) (target - car[0]) / car[1];
            // if this car takes longer than the fleet ahead, it can't catch it
            if (time > lastTime) {
                fleets++;
                lastTime = time;
            }
            // otherwise it catches up and joins that fleet
        }

        return fleets;
    }
}