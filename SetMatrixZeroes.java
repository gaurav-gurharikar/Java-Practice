// import java.util.ArrayList;
// import java.util.List;

public class SetMatrixZeroes {
    public static void main(String[] args) {
        int[][] matrix = {{0,1,2,0}, {3,4,5,2}, {1,3,1,5}};
        setZeroes(matrix);
        for(int m=0; m<matrix.length; m++) {
            for(int n=0; n<matrix[0].length; n++) {
                System.out.print(matrix[m][n]);
            }
            System.out.println();
        }
    }
    public static void setZeroes(int[][] matrix) {
        boolean column0 = false;
        boolean row0 = false;
        for(int m=0; m<matrix.length; m++) {
            if(matrix[m][0]==0) column0 = true;
        } 
        for(int n=0; n<matrix[0].length; n++) {
            if(matrix[0][n]==0) row0 = true;
        }
        for(int m=1; m<matrix.length; m++) {
            for(int n=1; n<matrix[0].length; n++) {
                if(matrix[m][n]==0) {
                    matrix[0][n]=0;
                    matrix[m][0]=0;
                }
            }
        }
        for(int m=1; m<matrix.length; m++) {
            for(int n=1; n<matrix[0].length; n++) {
                if(matrix[0][n]==0 || matrix[m][0]==0) {
                    matrix[m][n]=0;
                }
            }
        }
        if(column0) {
            for(int m=0; m<matrix.length; m++) matrix[m][0] = 0;
        }
        if(row0) {
            for(int n=0; n<matrix[0].length; n++) matrix[0][n] = 0;
        }




        // int[] rows = new int[matrix.length];
        // int[] columns = new int[matrix[0].length];
        // for(int m=0; m<matrix.length; m++) {
        //     for(int n=0; n<matrix[0].length; n++) {
        //         if(matrix[m][n]==0) {
        //             rows[m] = 1;
        //             columns[n] = 1;
        //         }
        //     }
        // }
        // for(int m=0; m<matrix.length; m++) {
        //     for(int n=0; n<matrix[0].length; n++) {
        //         if(rows[m]==1 || columns[n]==1) {
        //             matrix[m][n]=0;
        //         }
        //     }
        // }


    //     List<Integer> listM = new ArrayList<>();
    //     List<Integer> listN = new ArrayList<>();
    //     for(int m=0; m<matrix.length; m++) {
    //         for(int n=0; n<matrix[0].length; n++) {
    //             if(matrix[m][n]==0) {
    //                 listM.add(m);
    //                 listN.add(n);
    //             }
    //         }
    //     }
    //     while (!listM.isEmpty()) {
    //         int m=listM.get(0);
    //         int n=listN.get(0);
    //         markRow(m, matrix);
    //         markColumn(n, matrix);
    //         listM.remove(0);
    //         listN.remove(0);
    //     }
    // }
    // public static void markRow(int m, int[][] matrix) {
    //     for(int n=0; n<matrix[0].length; n++) {
    //         if(matrix[m][n]!=0) matrix[m][n]=0;
    //     }
    // }
    // public static void markColumn(int n, int[][] matrix) {
    //     for(int m=0; m<matrix.length; m++) {
    //         if(matrix[m][n]!=0) matrix[m][n]=0;
    //     }
    }
}