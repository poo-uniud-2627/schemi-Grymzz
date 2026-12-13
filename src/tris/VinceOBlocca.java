// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;
import java.util.ArrayList;
import java.util.List;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> valide = nuoveMosseValide(partita);
        Segno turno = partita.getTurno();

        for (Mossa mossa : valide) {
            if (vinceLaPartita(partita, mossa, turno)) return mossa;
        }
        for (Mossa mossa : valide) {
            if (vinceIlPiccolo(partita, mossa, turno)) return mossa;
        }
        for (Mossa mossa : valide) {
            if (vinceIlPiccolo(partita, mossa, turno.altro())) return mossa;
        }
        return valide.isEmpty() ? null : valide.get(0);
    }

    private List<Mossa> nuoveMosseValide(UltimateTris partita) {
        List<Mossa> mosse = new ArrayList<>();
        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(a, b, r, c)) {
                            mosse.add(new Mossa(a, b, r, c));
                        }
                    }
                }
            }
        }
        return mosse;
    }

    private boolean vinceIlPiccolo(UltimateTris partita, Mossa mossa, Segno segno) {
        Griglia<Segno> piccolo = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno valore = partita.get(mossa.rigaGrande(), mossa.colonnaGrande(), r, c);
                if (valore != null) piccolo.metti(r, c, valore);
            }
        }
        piccolo.metti(mossa.riga(), mossa.colonna(), segno);
        return piccolo.tris() == segno;
    }

    private boolean vinceLaPartita(UltimateTris partita, Mossa mossa, Segno segno) {
        if (!vinceIlPiccolo(partita, mossa, segno)) return false;

        Griglia<Segno> vincitori = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno vincitore = partita.getVincitore(r, c);
                if (vincitore != null) vincitori.metti(r, c, vincitore);
            }
        }
        vincitori.metti(mossa.rigaGrande(), mossa.colonnaGrande(), segno);
        return vincitori.tris() == segno;
    }
}
