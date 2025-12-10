public class SecondBigNumberInAnArray {
    public static void main(String[] args) {
        int[] nums = {5, 1, 9, 3, 9, 7};

        int resultado = segundo(nums);
        System.out.println("El segundo numero mayor del arreglo es: " + resultado);
        }

        public static int segundo(int[] a){

            int mayor = Integer.MIN_VALUE;
            int segundo = Integer.MIN_VALUE;

            for (int i = 0; i < a.length; i++) {
                int n = a[i];

                if (n>mayor){
                    segundo = mayor;
                    mayor = n;
                } else if (n < mayor && n> segundo){
                    segundo = n;
                }
            }
            return segundo;
        }   
    
}
