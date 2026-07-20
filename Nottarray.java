public class Nottarray {
    public static void main(String[] args) {
        //array initialize
       ;
//marks = new int [5];
//marks[0]=43;
//marks[1]=63;
//marks[2]=73;
//marks[3]=83;
//marks[4]=93;
int [] [] matrix1 = new int [2][2];
matrix1 [0][0]=22;
matrix1 [0][1]=27;
matrix1 [1][0]=24;
matrix1 [1][1]=20;


//System.out.println(marks[4]);
for (int i =0; i<matrix1.length; i++){
    for(int j =0; j<matrix1.length; j++){
        System.out.print(matrix1[j]);
        System.out.print(matrix1[i]);
    }
}
System.out.println("");

    }
}
