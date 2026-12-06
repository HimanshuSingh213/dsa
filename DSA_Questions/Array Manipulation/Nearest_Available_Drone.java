// 4024. Nearest Available Drone

// You are given a 2D integer array drones, where drones[i] = [xi, yi, rangei] represents
// the coordinates (xi, yi) and the travel range of the ith drone.
//
// You are also given an integer array target = [tx, ty] representing the coordinates
// of a target location.
//
// A drone can reach the target if the Manhattan distance between its location and the target
// is less than or equal to its range:
// Manhattan distance = |xi - tx| + |yi - ty| <= rangei
//
// Return the index of the reachable drone that has the minimum Manhattan distance to the
// target. If there is a tie, return the smallest index. If no drone can reach the target,
// return -1.

// Constraints:
// - 1 <= drones.length <= 100
// - drones[i] = [xi, yi, rangei]
// - target = [tx, ty]
// - -25 <= xi, yi, tx, ty <= 25
// - 1 <= rangei <= 100

public class Nearest_Available_Drone {

    // My Solution
    static int nearestDrone(int[][] drones, int[] target) {
        int idxMinDist = -1;
        int oldDist = Integer.MAX_VALUE;
        for (int i = 0; i < drones.length; i++) {
            int currentDist = Math.abs(target[0] - drones[i][0]) + Math.abs(target[1] - drones[i][1]);
            if (currentDist <= drones[i][2] && currentDist < oldDist) {
                oldDist = currentDist;
                idxMinDist = i;
            }
        }

        return idxMinDist;
    }

    public static void main(String[] args) {
        // --- Provided Example Test Cases ---

        // Example 1: Both can reach, drone 1 is closer (dist 3 vs dist 7)
        int[][] drones1 = { { 0, 0, 8 }, { 2, 2, 9 } };
        int[] target1 = { 3, 4 };
        int exp1 = 1;
        int res1 = nearestDrone(drones1, target1);
        System.out.println("Example 1: " + res1 + (res1 == exp1 ? " (Correct)" : " (Wrong)")); // Expected: 1

        // Example 2: Drone 1 and 2 tie with distance 2; return smallest index (1)
        int[][] drones2 = { { 2, 1, 5 }, { 4, 4, 5 }, { 6, 6, 8 } };
        int[] target2 = { 5, 5 };
        int exp2 = 1;
        int res2 = nearestDrone(drones2, target2);
        System.out.println("Example 2: " + res2 + (res2 == exp2 ? " (Correct)" : " (Wrong)")); // Expected: 1

        // Example 3: Drone distance 6 > range 5; no drone can reach
        int[][] drones3 = { { 4, 4, 5 } };
        int[] target3 = { 8, 6 };
        int exp3 = -1;
        int res3 = nearestDrone(drones3, target3);
        System.out.println("Example 3: " + res3 + (res3 == exp3 ? " (Correct)" : " (Wrong)")); // Expected: -1

        // --- Additional Test Cases ---

        // Test 1: Drone exactly on target (distance = 0)
        int[][] t1 = { { 2, 3, 5 } };
        int[] targetT1 = { 2, 3 };
        int expT1 = 0;
        int resT1 = nearestDrone(t1, targetT1);
        System.out.println("Test 1:    " + resT1 + (resT1 == expT1 ? " (Correct)" : " (Wrong)")); // Expected: 0

        // Test 2: Distance exactly equals range (boundary reach)
        int[][] t2 = { { 0, 0, 4 } };
        int[] targetT2 = { 2, 2 };
        int expT2 = 0;
        int resT2 = nearestDrone(t2, targetT2);
        System.out.println("Test 2:    " + resT2 + (resT2 == expT2 ? " (Correct)" : " (Wrong)")); // Expected: 0

        // Test 3: Distance strictly exceeds range by 1
        int[][] t3 = { { 0, 0, 3 } };
        int[] targetT3 = { 2, 2 };
        int expT3 = -1;
        int resT3 = nearestDrone(t3, targetT3);
        System.out.println("Test 3:    " + resT3 + (resT3 == expT3 ? " (Correct)" : " (Wrong)")); // Expected: -1

        // Test 4: Three-way tie at distance 1 -> must pick smallest index 0
        int[][] t4 = { { 1, 0, 5 }, { 0, 1, 5 }, { -1, 0, 5 } };
        int[] targetT4 = { 0, 0 };
        int expT4 = 0;
        int resT4 = nearestDrone(t4, targetT4);
        System.out.println("Test 4:    " + resT4 + (resT4 == expT4 ? " (Correct)" : " (Wrong)")); // Expected: 0

        // Test 5: First drone out of reach, second drone reachable
        int[][] t5 = { { 10, 10, 1 }, { 0, 0, 5 } };
        int[] targetT5 = { 1, 1 };
        int expT5 = 1;
        int resT5 = nearestDrone(t5, targetT5);
        System.out.println("Test 5:    " + resT5 + (resT5 == expT5 ? " (Correct)" : " (Wrong)")); // Expected: 1

        // Test 6: Later drone closer than earlier reachable drone
        int[][] t6 = { { 0, 0, 10 }, { 1, 1, 5 } };
        int[] targetT6 = { 2, 2 };
        int expT6 = 1;
        int resT6 = nearestDrone(t6, targetT6);
        System.out.println("Test 6:    " + resT6 + (resT6 == expT6 ? " (Correct)" : " (Wrong)")); // Expected: 1

        // Test 7: Negative coordinates
        int[][] t7 = { { -5, -5, 10 }, { -10, -10, 5 } };
        int[] targetT7 = { -4, -4 };
        int expT7 = 0;
        int resT7 = nearestDrone(t7, targetT7);
        System.out.println("Test 7:    " + resT7 + (resT7 == expT7 ? " (Correct)" : " (Wrong)")); // Expected: 0

        // Test 8: Extreme boundary values (-25, 25)
        int[][] t8 = { { -25, -25, 100 }, { 25, 25, 100 } };
        int[] targetT8 = { 25, 25 };
        int expT8 = 1;
        int resT8 = nearestDrone(t8, targetT8);
        System.out.println("Test 8:    " + resT8 + (resT8 == expT8 ? " (Correct)" : " (Wrong)")); // Expected: 1

        // Test 9: All drones out of range
        int[][] t9 = { { -20, -20, 2 }, { 20, 20, 2 } };
        int[] targetT9 = { 0, 0 };
        int expT9 = -1;
        int resT9 = nearestDrone(t9, targetT9);
        System.out.println("Test 9:    " + resT9 + (resT9 == expT9 ? " (Correct)" : " (Wrong)")); // Expected: -1
    }
}
