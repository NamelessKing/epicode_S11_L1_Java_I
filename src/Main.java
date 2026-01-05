//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*

Esercizio #1
Implementare i seguenti metodi:

moltiplica: accetta due interi e ritorna il loro prodotto

concatena: accetta una stringa e un intero e restituisce una stringa che concatena gli elementi

inserisciInArray: accetta un array di stringhe di cinque elementi ed una stringa e restituisce
un array di sei elementi in cui la stringa passata sia al terzo posto e le stringhe precedentemente
in quarta e quinta posizione siano rispettivamente in quinta e sesta.

Scrivere un main che invochi in sequenza i tre metodi realizzati

---

Esercizio #2
Implementare un metodo main che chiede all'utente di inserire tre stringhe da tastiera e scrive in
console la concatenazione delle stringhe in ordine di inserimento e in ordine di inserimento inverso.

---

Esercizio #3
Implementare i seguenti metodi

perimetroRettangolo che accetta la lunghezza decimale dei due lati di un rettangolo e ne calcola il perimetro

pariDispari che accetta un numero intero e restituisce 0 se il numero è pari e 1 se è dispari

perimetroTriangolo che accetta le lunghezze decimali dei lati di un triangolo e ne restituisca l'area
(è possibile usare la formula di Erone)

Scrivere un main che utilizzi in sequenza i tre metodi chiedendo l'input dei dati all'utente

* */

public class Main {
    public static void main(String[] args) {

        // Esercizio #1
        int a = 5;
        int b = 10;
        int prodotto = moltiplica(a, b);
        System.out.println("Il prodotto di " + a + " e " + b + " è: " + prodotto);

        String str = "Numero: ";
        int num = 42;
        String concatenated = concatena(str, num);
        System.out.println("La stringa concatenata è: " + concatenated);

        String[] array = {"uno", "due", "quattro", "cinque", "sei"};
        String toInsert = "tre";
        String[] newArray = inserisciInArray(array, toInsert);
        System.out.print("Il nuovo array è: ");
        for (String s : newArray) {
            System.out.print(s + " ");
        }

        // Esercizio #2
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String[] inputs = new String[3];
        for (int i = 0; i < 3; i++) {
            System.out.println("Inserisci la stringa " + (i + 1) + ": ");
            inputs[i] = scanner.nextLine();
        }
        StringBuilder normalOrder = new StringBuilder();
        StringBuilder reverseOrder = new StringBuilder();
        for (String input : inputs) {
            normalOrder.append(input);
        }
        for (int i = inputs.length - 1; i >= 0; i--) {
            reverseOrder.append(inputs[i]);
        }
        System.out.println("Concatenazione in ordine di inserimento: " + normalOrder);
        System.out.println("Concatenazione in ordine inverso: " + reverseOrder);


        // Esercizio #3
        System.out.print("Inserisci la lunghezza del primo lato del rettangolo: ");
        double lato1 = scanner.nextDouble();
        System.out.print("Inserisci la lunghezza del secondo lato del rettangolo: ");
        double lato2 = scanner.nextDouble();
        double perimetroRettangolo = perimetroRettangolo(lato1, lato2);
        System.out.println("Il perimetro del rettangolo è: " + perimetroRettangolo);

        System.out.print("Inserisci un numero intero: ");
        int numero = scanner.nextInt();
        int risultatoPariDispari = pariDispari(numero);
        System.out.println("Il numero è " + (risultatoPariDispari == 0 ? "pari" : "dispari"));
        System.out.print("Inserisci la lunghezza del primo lato del triangolo: ");
        double latoT1 = scanner.nextDouble();
        System.out.print("Inserisci la lunghezza del secondo lato del triangolo: ");
        double latoT2 = scanner.nextDouble();
        System.out.print("Inserisci la lunghezza del terzo lato del triangolo: ");
        double latoT3 = scanner.nextDouble();
        double areaTriangolo = areaTriangolo(latoT1, latoT2, latoT3);
        System.out.println("L'area del triangolo è: " + areaTriangolo);

    }

    /*
    Esercizio #1
    Implementare i seguenti metodi:

    moltiplica: accetta due interi e ritorna il loro prodotto

    concatena: accetta una stringa e un intero e restituisce una stringa che concatena gli elementi

    inserisciInArray: accetta un array di stringhe di cinque elementi ed una stringa e restituisce
    un array di sei elementi in cui la stringa passata sia al terzo posto e le stringhe precedentemente
    in quarta e quinta posizione siano rispettivamente in quinta e sesta.

    Scrivere un main che invochi in sequenza i tre metodi realizzati
     */
    private static int moltiplica(int a, int b) {
        return a * b;
    }

    private static String concatena(String str, int num) {
        return str + num;
    }

    private static String[] inserisciInArray(String[] array, String str) {
        if (array.length != 5) {
            throw new IllegalArgumentException("L'array deve contenere esattamente 5 elementi.");
        }
        String[] newArray = new String[6];
        System.arraycopy(array, 0, newArray, 0, 2);
        newArray[2] = str;
        System.arraycopy(array, 2, newArray, 3, 3);
        return newArray;
    }

    /*
    Esercizio #2
    Implementare un metodo main che chiede all'utente di inserire tre stringhe da tastiera e scrive in
    console la concatenazione delle stringhe in ordine di inserimento e in ordine di inserimento inverso.
     */
    // Vedi main sopra

    /*
    Esercizio #3

    Implementare i seguenti metodi

    perimetroRettangolo che accetta la lunghezza decimale dei due lati di un rettangolo e ne calcola il perimetro

    pariDispari che accetta un numero intero e restituisce 0 se il numero è pari e 1 se è dispari

    perimetroTriangolo che accetta le lunghezze decimali dei lati di un triangolo e ne restituisca l'area
    (è possibile usare la formula di Erone)

    Scrivere un main che utilizzi in sequenza i tre metodi chiedendo l'input dei dati all'utente
     */

    private static double perimetroRettangolo(double lato1, double lato2) {
        return 2 * (lato1 + lato2);
    }

    private static int pariDispari(int numero) {
        return (numero % 2 == 0) ? 0 : 1;
    }

    private static double areaTriangolo(double lato1, double lato2, double lato3) {
        double s = (lato1 + lato2 + lato3) / 2;
        return Math.sqrt(s * (s - lato1) * (s - lato2) * (s - lato3));
    }
}