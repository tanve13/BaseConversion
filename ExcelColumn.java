class Solution {
    public String convertToTitle(int n) {
        StringBuilder sb = new StringBuilder();

        while (n > 0) {
            n--; // convert to 0-indexed
            int rem = n % 26;
            sb.append((char) ('A' + rem));
            n = n / 26;
        }

        return sb.reverse().toString();
    }
}

public class ExcelColumn {
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.convertToTitle(1));   // A
        System.out.println(sol.convertToTitle(26));  // Z
        System.out.println(sol.convertToTitle(27));  // AA
        System.out.println(sol.convertToTitle(28));  // AB
        System.out.println(sol.convertToTitle(701)); // ZY
        System.out.println(sol.convertToTitle(702)); // ZZ
    }
}
