// Last updated: 12/28/2026, 12:05:13 PM
class Solution {
    private final String[] LESS_THAN_20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    private final String[] THOUSANDS = {"", "Thousand", "Million", "Billion"};

    public String numberToWords(int num) {
        if (num == 0) return "Zero";

        StringBuilder sb = new StringBuilder();
        int unitIndex = 0;

        while (num > 0) {
            int chunk = num % 1000;
            if (chunk != 0) {
                StringBuilder chunkSb = new StringBuilder();
                helper(chunk, chunkSb);
                if (unitIndex > 0) {
                    chunkSb.append(THOUSANDS[unitIndex]).append(" ");
                }
                sb.insert(0, chunkSb);
            }
            num /= 1000;
            unitIndex++;
        }

        return sb.toString().trim();
    }

    private void helper(int num, StringBuilder sb) {
        if (num == 0) return;
        if (num < 20) {
            sb.append(LESS_THAN_20[num]).append(" ");
        } else if (num < 100) {
            sb.append(TENS[num / 10]).append(" ");
            helper(num % 10, sb);
        } else {
            sb.append(LESS_THAN_20[num / 100]).append(" Hundred ");
            helper(num % 100, sb);
        }
    }
}