package cl.utalca;

public class InventarioLetras {

    private int[] conteo;
    private int totalCount;
    private int nonZeroCount;

    public InventarioLetras(String data) {
        conteo = new int[26];
        totalCount = 0;
        nonZeroCount = 0;

        if (data != null) {
            for (int i = 0; i < data.length(); i++) {
                char c = data.charAt(i);
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                    char minuscula = Character.toLowerCase(c);
                    int indice = minuscula - 'a';

                    if (conteo[indice] == 0) {
                        nonZeroCount++;
                    }
                    conteo[indice]++;
                    totalCount++;
                }
            }
        }
    }

    public int get(char letra) {
        if (!((letra >= 'a' && letra <= 'z') || (letra >= 'A' && letra <= 'Z'))) {
            throw new IllegalArgumentException("No es una letra valida.");
        }
        char minuscula = Character.toLowerCase(letra);
        int indice = minuscula - 'a';
        return conteo[indice];
    }

    public int size() {
        return totalCount;
    }

    public boolean isEmpty() {
        return nonZeroCount == 0;
    }

    public String toString() {
        String resultado = "[";
        for (int i = 0; i < 26; i++) {
            char letra = (char) ('a' + i);
            for (int j = 0; j < conteo[i]; j++) {
                resultado += letra;
            }
        }
        resultado += "]";
        return resultado;
    }

    public char encriptarCesar(char letra) {
        if (letra >= 'a' && letra <= 'z') {
            int posOriginal = letra - 'a';
            int nuevaPos = (posOriginal + 3) % 26;
            char letraCifrada = (char) ('a' + nuevaPos);
            return letraCifrada;
        } else if (letra >= 'A' && letra <= 'Z') {
            int posOriginal = letra - 'A';
            int nuevaPos = (posOriginal + 3) % 26;
            char letraCifrada = (char) ('A' + nuevaPos);
            return letraCifrada;
        }
        return letra;
    }

    public char desencriptarCesar(char letra) {
        if (letra >= 'a' && letra <= 'z') {
            int posOriginal = letra - 'a';
            int nuevaPos = (posOriginal - 3 + 26) % 26;
            char letraLimpia = (char) ('a' + nuevaPos);
            return letraLimpia;
        } else if (letra >= 'A' && letra <= 'Z') {
            int posOriginal = letra - 'A';
            int nuevaPos = (posOriginal - 3 + 26) % 26;
            char letraLimpia = (char) ('A' + nuevaPos);
            return letraLimpia;
        }
        return letra;
    }
}