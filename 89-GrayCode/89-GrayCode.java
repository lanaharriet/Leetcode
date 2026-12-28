// Last updated: 12/28/2026, 12:09:51 PM
class Solution {
    public List<Integer> grayCode(int n) {
        int total = 1 << n;
        List<Integer> result = new ArrayList<>(total);
        for (int i = 0; i < total; i++) {
            result.add(i ^ (i >> 1));
        }
        return result;
    }
}