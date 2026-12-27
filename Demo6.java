public class Demo6 {
    public static void main(String[] args) {
        int[][]marks=new int[3][3];
        marks[0][0]=20;
        marks[0][1]=16;
        marks[0][2]=18;
        marks[1][0]=18;
        marks[1][1]=35;
        marks[1][2]=15;
        marks[2][0]=56;
        marks[2][1]=87;
        marks[2][2]=94;
        for(int row=0;row<3;row++){
            for(int column=0;column<3;column++){
                System.out.print(marks[row][column]+" ");
            }
            System.out.println();
        }

    }
    
}
