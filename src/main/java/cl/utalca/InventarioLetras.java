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

    public void set(char letra, int valor) {
        if (!((letra >= 'a' && letra <= 'z') || (letra >= 'A' && letra <= 'Z')) || valor < 0) {
            throw new IllegalArgumentException("Valor o letra incorrecta.");
        }
        char minuscula = Character.toLowerCase(letra);
        int indice = minuscula - 'a';
        int valorAnterior = conteo[indice];
        conteo[indice] = valor;
        totalCount = totalCount - valorAnterior + valor;
        if (valorAnterior == 0 && valor > 0) {
            nonZeroCount++;
        } else if (valorAnterior > 0 && valor == 0) {
            nonZeroCount--;
        }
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
            return (char) ('a' + nuevaPos);
        } else if (letra >= 'A' && letra <= 'Z') {
            int posOriginal = letra - 'A';
            int nuevaPos = (posOriginal + 3) % 26;
            return (char) ('A' + nuevaPos);
        }
        return letra;
    }

    public char desencriptarCesar(char letra) {
        if (letra >= 'a' && letra <= 'z') {
            int posOriginal = letra - 'a';
            int nuevaPos = (posOriginal - 3 + 26) % 26;
            return (char) ('a' + nuevaPos);
        } else if (letra >= 'A' && letra <= 'Z') {
            int posOriginal = letra - 'A';
            int nuevaPos = (posOriginal - 3 + 26) % 26;
            return (char) ('A' + nuevaPos);
        }
        return letra;
    }

    public String encriptarPalabra(String palabra, int desplazamiento) {
        String resultado = "";
        if (palabra == null) return resultado;
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (desplazamiento == 3) {
                resultado += encriptarCesar(c);
            } else {
                if (c >= 'a' && c <= 'z') {
                    resultado += (char) ('a' + (c - 'a' + desplazamiento % 26 + 26) % 26);
                } else if (c >= 'A' && c <= 'Z') {
                    resultado += (char) ('A' + (c - 'A' + desplazamiento % 26 + 26) % 26);
                } else {
                    resultado += c;
                }
            }
        }
        return resultado;
    }

    public String desencriptarPalabra(String palabra, int desplazamiento) {
        String resultado = "";
        if (palabra == null) return resultado;
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (desplazamiento == 3) {
                resultado += desencriptarCesar(c);
            } else {
                if (c >= 'a' && c <= 'z') {
                    resultado += (char) ('a' + (c - 'a' - desplazamiento % 26 + 26) % 26);
                } else if (c >= 'A' && c <= 'Z') {
                    resultado += (char) ('A' + (c - 'A' - desplazamiento % 26 + 26) % 26);
                } else {
                    resultado += c;
                }
            }
        }
        return resultado;
    }

    public InventarioLetras amplifies(int n) {
        InventarioLetras nuevoInventario = new InventarioLetras("");
        for (int i = 0; i < 26; i++) {
            char letra = (char) ('a' + i);
            int multiplicacion = this.conteo[i] * n;
            nuevoInventario.set(letra, multiplicacion);
        }
        return nuevoInventario;
    }

    public InventarioLetras add(InventarioLetras otro) {
        InventarioLetras nuevoInventario = new InventarioLetras("");
        for (int i = 0; i < 26; i++) {
            char letra = (char) ('a' + i);
            int suma = this.conteo[i] + otro.conteo[i];
            nuevoInventario.set(letra, suma);
        }
        return nuevoInventario;
    }

    public InventarioLetras subtract(InventarioLetras otro) {
        InventarioLetras nuevoInventario = new InventarioLetras("");
        for (int i = 0; i < 26; i++) {
            int resta = this.conteo[i] - otro.conteo[i];
            if (resta < 0) {
                return null;
            }
            char letra = (char) ('a' + i);
            nuevoInventario.set(letra, resta);
        }
        return nuevoInventario;
    }
}