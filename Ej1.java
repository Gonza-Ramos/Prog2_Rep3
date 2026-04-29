public class Ej1 {
    public static void main(String[] args) {

        int numeros[] = {0, 4, 5, 7, 3, 5, 7, 9, 4, 2, 5, 7, -56};

        int Num_pares= 0;
        int Num_impares= 0;

        for (int i=0; i<numeros.length; i++) {
            if (numeros[i]%2== 0) {
                Num_pares++;
            }
        }

        System.out.println("Números pares del array es de: " + Num_pares);

        for (int i=0; i<numeros.length; i++) {
            if (numeros[i]%2==1) {
                Num_impares++;
            }
        }

        System.out.println("Números impares del array es de: " + Num_impares);
    }
}