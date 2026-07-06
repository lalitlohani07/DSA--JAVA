import java.util.*;

class Solution {

    public List<Integer> spiralOrder(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> result = new ArrayList<>();

        int startingrow = 0;
        int endingrow = m - 1;

        int startingcol = 0;
        int endingcol = n - 1;


        while (startingrow <= endingrow && startingcol <= endingcol) {
            for (int i = startingcol; i <= endingcol; i++) {

                result.add(matrix[startingrow][i]);

            }

            startingrow++;
            for (int i = startingrow; i <= endingrow; i++) {

                result.add(matrix[i][endingcol]);

            }

            endingcol--;
            
            if (startingrow <= endingrow) {

                for (int i = endingcol; i >= startingcol; i--) {

                    result.add(matrix[endingrow][i]);

                }

            }

            endingrow--;
            if (startingcol <= endingcol) {

                for (int i = endingrow; i >= startingrow; i--) {

                    result.add(matrix[i][startingcol]);

                }

            }

            startingcol++;

        }


        return result;
    }
}
