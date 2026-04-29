import java.util.Arrays;
public class Ej2 {
    public static void main(String[] args) {

        int vec1[] = {2,6,4,5,8,9,6,4};
        int vec2[] = {10,2,5,10,4,7,5,6};

        vec1[1] = 2;
        vec1[3] = 10;
        vec1[5] = 7;
        vec1[7] = 6;

        System.out.print("vec1 =[");

        for (int i=0; i<vec1.length; i++) {

            System.out.print(vec1[i]);
            System.out.print(",");
        }

        System.out.print("]");
        System.out.println(" ");

        vec2[1] = 6;
        vec2[3] = 5;
        vec2[5] = 9;
        vec2[7] = 4;

        System.out.print("vec2 =[");
        for (int i=0; i<vec2.length; i++) {

            System.out.print(vec2[i]);
            System.out.print(",");
        }
        System.out.print("]");
    }
}