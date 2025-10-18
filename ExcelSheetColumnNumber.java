class ExcelSheetColumnNumber {
    public int titleToNumber(String columnTitle) {
        int result = 0;
        for (char ch : columnTitle.toCharArray()) {
            result = result * 26 + (ch - 'A' + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        ExcelSheetColumnNumber colNum = new ExcelSheetColumnNumber();
        System.out.println(colNum.titleToNumber("A"));   // 1
        System.out.println(colNum.titleToNumber("AB"));  // 28
        System.out.println(colNum.titleToNumber("ZY"));  // 701
    }
}
