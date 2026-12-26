class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] arr = new boolean[101];

        // Toggle the bulbs
        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            arr[num] = !arr[num];
        }

        // Store the bulbs that are ON
        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (arr[i]) {
                result.add(i);
            }
        }

        return result;
    }
}