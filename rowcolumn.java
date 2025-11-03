public class rowcolumn {
    public static void main(String[] args) {
        int[][]arr = new int[2][3];
        arr[0][0]=20;
        arr[0][1]=30;
       

        arr[1][0]=50;
        arr[1][1]=60;
        arr[1][2]=70;
      
       

        for (int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.print(arr[i][j]+"  ");
            }
            System.out.println();
        }
    }
}
