
class Solution {
    public ArrayList<Integer> topKFreq(int[] arr, int k) {

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int[][] nums = new int[map.size()][2];

        int i = 0;

        for(int key : map.keySet()) {
            nums[i][0] = key;
            nums[i][1] = map.get(key);
            i++;
        }

        Arrays.sort(nums, (a, b) -> {
            if(a[1] == b[1]) {
                return b[0] - a[0];
            }
            return b[1] - a[1];
        });

        ArrayList<Integer> list = new ArrayList<>();

        for(int z = 0; z < k; z++) {
            list.add(nums[z][0]);
        }

        return list;
    }
}
