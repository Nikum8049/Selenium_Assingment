package Pattern;

public class NumberPattern {
    public static void main(String[] args) {
/*
        1
        23
        456
        78910
                */

        int i=0;
        for(int row=1;row<=4;row++){
            for(int col=1;col<=row;col++){
                i++;
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
