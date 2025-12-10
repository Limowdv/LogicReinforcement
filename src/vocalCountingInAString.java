public class vocalCountingInAString {
    public static void main(String[] args) {
        String palabra = "Hola soy German";
        int vocales = conteoDeVocales(palabra);
        System.out.println("La palabra: " + palabra + " tiene un total de: " + vocales + "vocales");
        
    }

    public static int conteoDeVocales(String palabra) {
        int contador = 0;
        String vocals = "AaEeIiOoUu";
        for (int i = 0; i < palabra.length(); i++) {
            if(vocals.contains(String.valueOf(palabra.charAt(i)))){
                contador++;
            }            
        }
        return contador;
    }
    
}
