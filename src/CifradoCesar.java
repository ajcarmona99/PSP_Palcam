// El cigrado César consiste en desplazar cada letra del abecedario en un determinado número de posiciones.
// Por ejemplo si utilizamos una clave de 3.
// A -> D
// B -> E

public class CifradoCesar {

    static String cifrar(String texto, int clave){
        String resultado = "";

        for (char letra : texto.toCharArray()){
            if (letra >= 'A' && letra<='Z'){
                letra = (char) ('A' + Math.floorMod(letra - 'A' + clave, 26));
            }

            resultado += letra;
        }

        return resultado;
    }

    static String descifrar(String texto, int clave){
        return cifrar(texto, -clave);
    }

    public static void main(String[] args) {
        String mensaje = "HOLA MUNDO";

        int clave = 3;

        String secreto = cifrar(mensaje, clave);

        System.out.println("Original: " + mensaje);
        System.out.println("Cifrado: " + secreto);
        System.out.println("Descifrado: " + descifrar(secreto, clave));
    }


    }

