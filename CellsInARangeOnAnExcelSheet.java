
import java.util.ArrayList;
import java.util.List;

class CellsInARangeOnAnExcelSheet {
    public List<String> cellsInRange(String s) {
        List<String> result = new ArrayList<>();
        char startCol = s.charAt(0);
        char endCol = s.charAt(3);
        char startRow = s.charAt(1);
        char endRow = s.charAt(4);

        for (char c = startCol; c <= endCol; c++) {
            for (char r = startRow; r <= endRow; r++) {
                result.add("" + c + r);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        CellsInARangeOnAnExcelSheet solution = new CellsInARangeOnAnExcelSheet();
        String s = "K1:L2";
        List<String> result = solution.cellsInRange(s);
        System.out.println("Cells in range: " + result);
    }
}
