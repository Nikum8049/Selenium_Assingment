package Pattern;

public class AbcdPattern {
    public static void main(String[] args) {
        /*
        A
        BC
        DEF
        GHIJ
        KLMNO
            */



        int lines = 7;
        int startCount = 1;
        char ch = 'A';
        for(int j=1;j<=lines;j++)
        {
            for(int i=1;i<=startCount;i++)
            {
                System.out.print(ch++);
            }
            System.out.println();
            startCount++;
        }
    }
}
