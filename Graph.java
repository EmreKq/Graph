public class Graph {
    private final int anzahl = 5;     //definiert den Endwert 
    private char[] knoten = new char[anzahl]; //Knoten wird im Programm implementiert
    private boolean[][] adjazenzMatrix = new boolean[anzahl][anzahl]; // Feld wird in einem zweidimensionalen Array erstellt
    private int anzahlKnoten = 0; //Anzahl an Knoten wird auf 0 festgesetzt 

    public Graph() {
        for (int i = 0; i<anzahl; i++){ //jedes Mal wenn i kleiner ist als Anzahl wird dies um 1 erhöht
            knoten[i] = ' ';  //bis der Fall nicht mehr durchgesetzt wird, wird der Array auch nicht definiert
        }
        for (int i = 0; i<anzahl; i++){  //gleichzeitig wird auch j um 1 erhöht 
            for (int j = 0; j < anzahl; j++){
                adjazenzMatrix[i][j] = false; //der zweidimensionale Array wird auf false gestellt 
            }
        }
    }

    public void knotenHinzu(char k){ //Knoten wird eingefügt
        knoten[anzahlKnoten] = k;
        anzahlKnoten++; // Anzahl der Knoiten wird um eins erhöht
    }


    public int sucheKnotenIndex(char zeichen){
        int kIndex = -1;
        int zaehler = 0;
        while (kIndex == -1 && zaehler < anzahl){
            if (knoten[zaehler] == zeichen){
                kIndex = zaehler;
            } else {
                zaehler++;
            }
        }
        return kIndex;
    }

    public void kanteHinzu(char k1, char k2){
        int indexK1 = sucheKnotenIndex(k1);
        int indexK2 = sucheKnotenIndex(k2);
        if (indexK1 != -1 && indexK2 != -1) {
            adjazenzMatrix[indexK1][indexK2] = true;
            adjazenzMatrix[indexK2][indexK1] = true;
        }
    }

    public boolean hatKante(char k1, char k2){
        int indexK1 = sucheKnotenIndex(k1);
        int indexK2 = sucheKnotenIndex(k2);
        if (indexK1 != -1 && indexK2 != -1) {
            return adjazenzMatrix[indexK1][indexK2];
        } else {
            return false;
        }
    }

    public boolean istRundWeg(String  weg){
        return true;
    }
}
