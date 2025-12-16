package textos;

public class Utils {

    public static String desordenaPalabras(String texto) {
        String[] array = textoAArray(texto);
        String[] aux = NewArray(array);
        int[] randoms = new int[array.length];
        for (int i = 0; i < randoms.length; i++) {
            int random = (int) (Math.random() * cuentaPalabras(texto));
            for (int j = 0; j < randoms.length; j++) {
                while (randoms[j] == random) {
                    random = (int) (Math.random() * cuentaPalabras(texto));
                }
            }
            randoms[i] = random;
        }
        for (int i = 0; i < array.length; i++) {
            aux[i] = array[randoms[i]];
        }
        return arrayATexto(aux);
    }

    public static void resumenTexto(String texto) {
        String[] array = textoAArray(texto);
        for (int i = 0; i < array.length; i++) {
            int nPalabras = 0;
            for (int j = 0; j < array.length; j++) {
                if (array[j].equals(array[i])) {
                    nPalabras++;
                }
            }
            System.out.printf("%s (%d)%n", array[i], nPalabras);
        }
    }

    public static String obtenerPalabra(String texto, int posicion) {
        String[] array = textoAArray(texto);
        return array[posicion];
    }

    public static String invertirPalabras(String texto) {
        return arrayATexto(invertirArray(textoAArray(texto)));
    }

    public static String[] invertirArray(String[] array) {
        String[] aux = NewArray(array);
        int nAux = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            aux[nAux++] = array[i];
        }
        return aux;
    }

    public static String reduceEspacios(String texto) {
        return arrayATexto(textoAArray(texto));
    }

    private static String[] NewArray(String[] array) {
        String[] aux = new String[array.length];
        return aux;
    }

    public static String arrayATexto(String[] array) {
        String texto = "";
        for (int i = 0; i < array.length; i++) {
            texto += array[i] + " ";
        }
        return texto;
    }

    public static String[] textoAArray(String texto) {
        String[] array = new String[cuentaPalabras(texto)];
        int nArray = 0;
        String palabra = "";
        for (int i = 0; i < texto.length(); i++) {
            String letra = texto.charAt(i) + "";
            String letranext = texto.charAt((i < texto.length() - 1) ? i + 1 : i) + "";
            if (!letra.equals(" ")) {
                palabra += letra;
            }
            if (!letra.equals(" ") && letranext.equals(" ")) {
                array[nArray++] = palabra;
                palabra = "";
            }
        }
        return array;
    }

    public static int cuentaPalabras(String texto) {
        int nPalabras = 0;
        for (int i = 0; i < texto.length(); i++) {
            String letra = texto.charAt(i) + "";
            String letranext = texto.charAt((i < texto.length() - 1) ? i + 1 : i) + "";
            if (!letra.equals(" ") && letranext.equals(" ")) {
                nPalabras++;
            }
        }
        return nPalabras;
    }

}
